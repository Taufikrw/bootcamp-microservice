package org.bootcamp.productservice.controllers;

import lombok.RequiredArgsConstructor;
import org.bootcamp.productservice.dto.request.ReqClaimPokemonDto;
import org.bootcamp.productservice.dto.request.ReqTradeDto;
import org.bootcamp.productservice.dto.response.*;
import org.bootcamp.productservice.services.PokemonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/pokemon")
@RequiredArgsConstructor
public class PokemonController {
    private final PokemonService pokemonService;

    @PostMapping("/claim-starters")
    public ResponseEntity<BaseResponse<List<ResClaimStarterDto>>> claimStarters(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody ReqClaimPokemonDto request
    ) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token is invalid or does not exist");
        }

        String token = authHeader.substring(7);
        ResClaimPokemonMessageDto result = pokemonService.claimPokemon(request, token);
        
        String message = "Pokemon claim successfully done";
        if (!result.getMissingPokemonIds().isEmpty()) {
            message += ". Warning: IDs " + result.getMissingPokemonIds() + " not found";
        }
        
        BaseResponse<List<ResClaimStarterDto>> response = BaseResponse.success(message, result.getClaimedPokemons());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/my-pokemon")
    public ResponseEntity<BaseResponse<List<ResMyPokemonDto>>> myPokemon(
            @RequestHeader("Authorization") String authHeader,
            @RequestParam(required = false) String rarity
    ) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token is invalid or does not exist");
        }

        String token = authHeader.substring(7);
        List<ResMyPokemonDto> pokemon = pokemonService.getMyPokemon(rarity, token);
        BaseResponse<List<ResMyPokemonDto>> response = BaseResponse.success("Successfully get my pokemon", pokemon);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}/pokemon")
    public ResponseEntity<BaseResponse<ResUserPokemonDto>> getUserPokemonCollection(
            @RequestHeader("Authorization") String token,
            @PathVariable("userId") Long userId) {
        ResUserPokemonDto userPokemon = pokemonService.getUserPokemon(userId);
        BaseResponse<ResUserPokemonDto> response = BaseResponse.success("Successfully get pokemon collection", userPokemon);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/exchange")
    public ResponseEntity<BaseResponse<ResPokemonTradeDto>> tradePokemon(
            @RequestHeader("Authorization") String authHeader,
            @RequestBody ReqTradeDto request
    ) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token is invalid or does not exist");
        }
        String token = authHeader.substring(7);
        ResPokemonTradeDto tradePokemon = pokemonService.executeTrade(token, request);
        BaseResponse<ResPokemonTradeDto> response = BaseResponse.success("Successfully trade pokemon", tradePokemon);
        return ResponseEntity.ok(response);
    }
}
