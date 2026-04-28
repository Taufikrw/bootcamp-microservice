package org.bootcamp.productservice.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "trade_history")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TradeHistoryEntity extends BaseEntity {
    @Column(name = "requester_id", nullable = false)
    private Long requesterId;

    @Column(name = "receiver_id", nullable = false)
    private Long receiverId;

    @Column(name = "requester_pokemon_id", nullable = false)
    private String requesterPokemonId;

    @Column(name = "receiver_pokemon_id", nullable = false)
    private String receiverPokemonId;

    @Column(name = "status")
    private String status = "Completed";
}
