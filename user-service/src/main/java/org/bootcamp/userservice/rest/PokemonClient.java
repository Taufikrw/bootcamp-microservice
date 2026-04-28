package org.bootcamp.userservice.rest;

import org.bootcamp.userservice.dto.response.BaseResponse;
import org.bootcamp.userservice.dto.response.ResFeignPokemonDetailDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "product-service", path = "/product-service")
public interface PokemonClient {
    @GetMapping("/api/products/{id}")
    BaseResponse<ResFeignPokemonDetailDto> getDetailPokemon(
            @PathVariable String id
    );
}
