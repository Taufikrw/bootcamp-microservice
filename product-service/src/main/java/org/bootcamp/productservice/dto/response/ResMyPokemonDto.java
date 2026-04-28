package org.bootcamp.productservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bootcamp.productservice.entities.UserPokemonEntity;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResMyPokemonDto {
    private String pokemonId;

    private String name;

    private String rarity;

    private LocalDateTime acquiredAt;

    public static ResMyPokemonDto fromEntity(UserPokemonEntity entity) {
        if (entity == null) {
            return null;
        }

        ResMyPokemonDto dto = new ResMyPokemonDto();
        dto.setPokemonId(entity.getPokemon().getId());
        dto.setName(entity.getPokemon().getName());
        dto.setRarity(entity.getPokemon().getRarity());
        dto.setAcquiredAt(entity.getAcquiredAt());
        return dto;
    }
}
