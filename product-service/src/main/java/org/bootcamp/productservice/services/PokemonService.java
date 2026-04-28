package org.bootcamp.productservice.services;

import org.bootcamp.productservice.dto.request.ReqClaimPokemonDto;
import org.bootcamp.productservice.dto.request.ReqTradeDto;
import org.bootcamp.productservice.dto.response.*;

import java.util.List;

public interface PokemonService {
    ResClaimPokemonMessageDto claimPokemon(ReqClaimPokemonDto request, String token);
    List<ResMyPokemonDto> getMyPokemon(String rarity, String token);


    ResUserPokemonDto getUserPokemon(Long userId);

    ResPokemonTradeDto executeTrade(String token, ReqTradeDto request);
}
