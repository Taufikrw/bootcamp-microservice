package org.bootcamp.userservice.services.impl;

import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bootcamp.userservice.dto.response.BaseResponse;
import org.bootcamp.userservice.dto.response.ResFeignPokemonDetailDto;
import org.bootcamp.userservice.exceptions.DataNotFoundException;
import org.bootcamp.userservice.rest.PokemonClient;
import org.bootcamp.userservice.services.PokemonService;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class PokemonServiceImpl implements PokemonService {
    private final PokemonClient pokemonClient;

    @Override
    public ResFeignPokemonDetailDto getPokemonById(String id) {
        try {
            BaseResponse<ResFeignPokemonDetailDto> rawResponse = pokemonClient.getDetailPokemon(id);
            return rawResponse.getData();
        } catch (FeignException.NotFound e) {
            log.error("Error calling Pokemon API: {}", e.getMessage(), e);
            throw new DataNotFoundException("Pokemon tidak ditemukan");
        }
    }
}
