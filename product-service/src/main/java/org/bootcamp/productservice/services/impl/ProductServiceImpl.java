package org.bootcamp.productservice.services.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bootcamp.productservice.dto.common.ConstantVariable;
import org.bootcamp.productservice.dto.response.ResPokemonCardDto;
import org.bootcamp.productservice.dto.response.ResPokemonTcgDto;
import org.bootcamp.productservice.entities.PokemonCardEntity;
import org.bootcamp.productservice.exceptions.DataNotFoundException;
import org.bootcamp.productservice.repositories.PokemonCardRepository;
import org.bootcamp.productservice.rest.PokemonCardClient;
import org.bootcamp.productservice.services.ProductService;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final PokemonCardRepository pokemonCardRepository;
    private final PokemonCardClient pokemonCardClient;
    private final ObjectMapper objectMapper;

    @Async
    @Override
    public void syncDataByThirdPartyApi() {
        ResPokemonTcgDto response;
        try {
            response = pokemonCardClient.searchCards("");
        } catch (Exception e) {
            log.error("Error calling Pokemon API: {}", e.getMessage(), e);
            return;
        }

        if (response == null || response.getData() == null || response.getData().isEmpty()) {
            log.warn("Response is null or data is missing!");
            return;
        }

        List<PokemonCardEntity> cardsToSave = new ArrayList<>();

        for (ResPokemonCardDto externalData : response.getData()) {
            try {
                if (externalData.getId() == null) {
                    log.warn("Skipping card with null ID: {}", externalData.getName());
                    continue;
                }

                PokemonCardEntity card = new PokemonCardEntity();
                card.setId(externalData.getId());
                card.setName(externalData.getName() != null ? externalData.getName() : "Unknown");
                card.setRarity(externalData.getRarity() != null ? externalData.getRarity() : "Common");
                card.setRawData(objectMapper.valueToTree(externalData));

                cardsToSave.add(card);

            } catch (Exception e) {
                log.error("Failed to map card {}: {}", externalData.getName(), e.getMessage(), e);
            }
        }

        if (!cardsToSave.isEmpty()) {
            pokemonCardRepository.saveAll(cardsToSave);
            log.info("Berhasil menyimpan/memperbarui {} kartu Pokemon!", cardsToSave.size());
        } else {
            log.info("Tidak ada kartu baru yang perlu disinkronisasi.");
        }
    }

    @Override
    @Cacheable(
            value = ConstantVariable.POKEMON_DETAIL, key = "#p0"
    )
    public ResPokemonCardDto getPokemonById(String id) {
        Optional<PokemonCardEntity> pokemonCardOpt = pokemonCardRepository.findById(id);
        if (pokemonCardOpt.isEmpty()) {
            throw new DataNotFoundException("Pokemon tidak ditemukan");
        }
        PokemonCardEntity pokemonCard =  pokemonCardOpt.get();
        return new ResPokemonCardDto(
                pokemonCard.getId(),
                pokemonCard.getName(),
                pokemonCard.getRarity()
        );
    }
}
