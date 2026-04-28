package org.bootcamp.productservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bootcamp.productservice.entities.UserPokemonEntity;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResClaimStarterDto {
    private String pokemonId;

    private String name;

    private LocalDateTime acquiredAt;

    public static ResClaimStarterDto fromEntity(UserPokemonEntity entity) {
        if (entity == null) {
            return null;
        }

        ResClaimStarterDto dto = new ResClaimStarterDto();
        dto.setPokemonId(entity.getPokemon().getId());
        dto.setName(entity.getPokemon().getName());
        dto.setAcquiredAt(entity.getAcquiredAt());
        return dto;
    }
}
