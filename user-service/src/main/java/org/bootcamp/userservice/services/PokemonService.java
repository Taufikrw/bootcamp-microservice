package org.bootcamp.userservice.services;

import org.bootcamp.userservice.dto.response.ResFeignPokemonDetailDto;

public interface PokemonService {
    ResFeignPokemonDetailDto getPokemonById(String id);
}
