package org.bootcamp.productservice.dto.request;

import lombok.Data;

@Data
public class ReqTradeDto {
    private Long receiverId;

    private String myPokemonId;

    private String receiverPokemonId;
}
