package org.bootcamp.userservice.controllers;

import lombok.RequiredArgsConstructor;
import org.bootcamp.userservice.dto.response.BaseResponse;
import org.bootcamp.userservice.dto.response.ResFeignPokemonDetailDto;
import org.bootcamp.userservice.services.PokemonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pokemon")
@RequiredArgsConstructor
public class PokemonController {
    private final PokemonService pokemonService;

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<ResFeignPokemonDetailDto>> getUserById(
            @PathVariable String id
    ) {
        ResFeignPokemonDetailDto resp = pokemonService.getPokemonById(id);
        BaseResponse<ResFeignPokemonDetailDto> res = BaseResponse.success("Success Get Pokemon", resp);
        return ResponseEntity.ok(res);
    }
}
