package org.bootcamp.productservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResClaimPokemonMessageDto {
    private List<ResClaimStarterDto> claimedPokemons;
    private List<String> missingPokemonIds;
}
