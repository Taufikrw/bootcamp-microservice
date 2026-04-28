package org.bootcamp.schedulerservice.rest;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "product-service", path = "/product-service")
public interface PokemonClient {
    @GetMapping("/api/products/sync")
    void syncDataPokemon();
}
