package org.bootcamp.productservice.services;

import org.bootcamp.productservice.dto.response.ResPokemonCardDto;

public interface ProductService {
    void syncDataByThirdPartyApi();
    ResPokemonCardDto getPokemonById(String id);

}
