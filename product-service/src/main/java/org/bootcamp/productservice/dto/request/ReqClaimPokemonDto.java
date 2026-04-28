package org.bootcamp.productservice.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class ReqClaimPokemonDto {
    @NotEmpty(message = "Pokemon IDs cannot be empty")
    @Size(max = 3, message = "Maximum 3 pokemon IDs allowed")
    private List<String> pokemonIds;
}
