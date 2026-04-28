package org.bootcamp.productservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bootcamp.productservice.entities.UserPokemonEntity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResUserPokemonDto {
    private String name;

    private String email;

    private List<ResMyPokemonDto> pokemon;

    public static ResUserPokemonDto fromEntity(List<UserPokemonEntity> userPokemon, ResUserDetailDto user) {
        if (userPokemon == null || user == null) {
            return null;
        }

        ResUserPokemonDto dto = new ResUserPokemonDto();
        dto.setName(user.getFullName());
        dto.setEmail(user.getEmail());

        List<ResMyPokemonDto> pokemonDtos = new ArrayList<>();
        for (UserPokemonEntity up: userPokemon) {
            pokemonDtos.add(ResMyPokemonDto.fromEntity(up));
        }
        dto.setPokemon(pokemonDtos);

        return dto;
    }
}
