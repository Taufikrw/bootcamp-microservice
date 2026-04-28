package org.bootcamp.productservice.services.impl;

import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.bootcamp.productservice.dto.request.ReqClaimPokemonDto;
import org.bootcamp.productservice.dto.request.ReqTradeDto;
import org.bootcamp.productservice.dto.response.*;
import org.bootcamp.productservice.entities.PokemonCardEntity;
import org.bootcamp.productservice.entities.TradeHistoryEntity;
import org.bootcamp.productservice.entities.UserPokemonEntity;
import org.bootcamp.productservice.exceptions.BadRequestException;
import org.bootcamp.productservice.exceptions.DataNotFoundException;
import org.bootcamp.productservice.repositories.PokemonCardRepository;
import org.bootcamp.productservice.repositories.TradeHistoryRepository;
import org.bootcamp.productservice.repositories.UserPokemonRepository;
import org.bootcamp.productservice.rest.UserClient;
import org.bootcamp.productservice.services.PokemonService;
import org.bootcamp.productservice.utils.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PokemonServiceImpl implements PokemonService {
    private final UserPokemonRepository userPokemonRepository;
    private final PokemonCardRepository pokemonCardRepository;
    private final TradeHistoryRepository tradeHistoryRepository;
    private final UserClient userClient;
    private final JwtUtil jwtUtil;

    @Override
    @Transactional
    public ResClaimPokemonMessageDto claimPokemon(ReqClaimPokemonDto request, String token) {
        Long userId = jwtUtil.extractUserId(token);
        if (userPokemonRepository.countByUserId(userId) > 0) {
            throw new BadRequestException("User has already claimed Pokemon");
        }

        List<String> uniqueIds = new ArrayList<>();
        for (String id : request.getPokemonIds()) {
            if (!uniqueIds.contains(id)) {
                uniqueIds.add(id);
            }
        }

        List<PokemonCardEntity> foundPokemons = pokemonCardRepository.findAllById(uniqueIds);
        if (foundPokemons.isEmpty()) {
            throw new DataNotFoundException("Pokemon Not Found");
        }

        List<String> foundIds = new ArrayList<>();
        for (PokemonCardEntity pokemon : foundPokemons) {
            foundIds.add(pokemon.getId());
        }
        List<String> missingIds = new ArrayList<>();
        for (String id : uniqueIds) {
            if (!foundIds.contains(id)) {
                missingIds.add(id);
            }
        }

        List<UserPokemonEntity> savedUserPokemon = new ArrayList<>();
        for (PokemonCardEntity pokemonCard : foundPokemons) {
            UserPokemonEntity userPokemon = new UserPokemonEntity();
            userPokemon.setUserId(userId);
            userPokemon.setPokemon(pokemonCard);
            userPokemon.setAcquiredAt(LocalDateTime.now());

            savedUserPokemon.add(userPokemon);
        }

        userPokemonRepository.saveAll(savedUserPokemon);

        List<ResClaimStarterDto> responseList = new ArrayList<>();
        for (UserPokemonEntity up : savedUserPokemon) {
            responseList.add(ResClaimStarterDto.fromEntity(up));
        }

        ResClaimPokemonMessageDto result = new ResClaimPokemonMessageDto();
        result.setClaimedPokemons(responseList);
        result.setMissingPokemonIds(missingIds);

        return result;
    }

    @Override
    public List<ResMyPokemonDto> getMyPokemon(String rarity, String token) {
        Long userId = jwtUtil.extractUserId(token);
        List<UserPokemonEntity> myPokemons;
        if (rarity != null && !rarity.trim().isEmpty()) {
            myPokemons = userPokemonRepository.findByUserIdAndPokemonRarityIgnoreCase(userId, rarity);
        } else {
            myPokemons = userPokemonRepository.findByUserId(userId);
        }

        List<ResMyPokemonDto> responseList = new ArrayList<>();
        for (UserPokemonEntity up: myPokemons) {
            responseList.add(ResMyPokemonDto.fromEntity(up));
        }

        return responseList;
    }

    @Override
    public ResUserPokemonDto getUserPokemon(Long userId) {
        BaseResponse<ResUserDetailDto> user;
        try {
            user = userClient.getDetailUser(userId);
        } catch (FeignException.NotFound e) {
            throw new DataNotFoundException("User Not Found");
        } catch (FeignException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to validate target user to User Service.");
        }

        List<UserPokemonEntity> pokemons = userPokemonRepository.findByUserId(userId);

        return ResUserPokemonDto.fromEntity(pokemons, user.getData());
    }

    @Override
    @Transactional
    public ResPokemonTradeDto executeTrade(String token, ReqTradeDto request) {
        Long requesterId = jwtUtil.extractUserId(token);
        if (requesterId.equals(request.getReceiverId())) {
            throw new BadRequestException("Cannot trade with yourself");
        }

        try {
            userClient.getDetailUser(request.getReceiverId());
        } catch (FeignException.NotFound e) {
            throw new DataNotFoundException("User receiver not found");
        }

        UserPokemonEntity requesterPokemon = userPokemonRepository
                .findFirstByUserIdAndPokemonId(requesterId, request.getMyPokemonId())
                .orElseThrow(() -> new BadRequestException("You don't have any Pokemon to trade"));

        UserPokemonEntity receiverPokemon = userPokemonRepository
                .findFirstByUserIdAndPokemonId(request.getReceiverId(), request.getReceiverPokemonId())
                .orElseThrow(() -> new BadRequestException("Receiver user does not have the Pokemon you requested"));

        String requesterRarity = requesterPokemon.getPokemon().getRarity();
        String receiverRarity = receiverPokemon.getPokemon().getRarity();

        if (requesterRarity == null || !requesterRarity.equalsIgnoreCase(receiverRarity)) {
            throw new BadRequestException("Rarity is not the same, trade cannot be made");
        }

        PokemonCardEntity mstRequesterPokemon = requesterPokemon.getPokemon();
        PokemonCardEntity mstReceiverPokemon = receiverPokemon.getPokemon();

        // DELETE
        userPokemonRepository.delete(requesterPokemon);
        userPokemonRepository.delete(receiverPokemon);

        // INSERT
        UserPokemonEntity newRequesterPokemon = new UserPokemonEntity();
        newRequesterPokemon.setUserId(requesterId);
        newRequesterPokemon.setPokemon(mstReceiverPokemon);
        newRequesterPokemon.setAcquiredAt(LocalDateTime.now());

        UserPokemonEntity newReceiverPokemon = new UserPokemonEntity();
        newReceiverPokemon.setUserId(request.getReceiverId());
        newReceiverPokemon.setPokemon(mstRequesterPokemon);
        newReceiverPokemon.setAcquiredAt(LocalDateTime.now());

        userPokemonRepository.save(newRequesterPokemon);
        userPokemonRepository.save(newReceiverPokemon);

        TradeHistoryEntity history = new TradeHistoryEntity();
        history.setRequesterId(requesterId);
        history.setReceiverId(request.getReceiverId());
        history.setRequesterPokemonId(request.getMyPokemonId());
        history.setReceiverPokemonId(request.getReceiverPokemonId());
        history.setStatus("Completed");
        TradeHistoryEntity savedHistory = tradeHistoryRepository.save(history);

        return ResPokemonTradeDto.fromEntity(savedHistory);
    }
}
