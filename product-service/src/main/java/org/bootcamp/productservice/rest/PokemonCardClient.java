package org.bootcamp.productservice.rest;

import org.bootcamp.productservice.dto.response.ResPokemonTcgDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "pokemonClient", url = "https://api.pokemontcg.io/v2")
public interface PokemonCardClient {
    @GetMapping("/cards")
    ResPokemonTcgDto searchCards(@RequestParam("q") String query);
}
