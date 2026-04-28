package org.bootcamp.productservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bootcamp.productservice.entities.TradeHistoryEntity;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResPokemonTradeDto {
    private Long id;

    private Long requesterId;

    private Long receiverId;

    private String requesterPokemonId;

    private String receiverPokemonId;

    private LocalDateTime tradedAt;

    public static ResPokemonTradeDto fromEntity(TradeHistoryEntity entity) {
        if (entity == null) {
            return null;
        }

        ResPokemonTradeDto dto = new ResPokemonTradeDto();
        dto.setId(entity.getId());
        dto.setRequesterId(entity.getRequesterId());
        dto.setReceiverId(entity.getReceiverId());
        dto.setRequesterPokemonId(entity.getRequesterPokemonId());
        dto.setReceiverPokemonId(entity.getReceiverPokemonId());
        dto.setTradedAt(entity.getCreatedAt());
        return dto;
    }
}
