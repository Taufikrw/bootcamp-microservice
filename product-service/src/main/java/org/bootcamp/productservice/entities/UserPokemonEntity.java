package org.bootcamp.productservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_pokemon")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserPokemonEntity extends BaseEntity {
    @Column(name = "user_id")
    private Long userId;

    @ManyToOne
    @JoinColumn(name = "pokemon_id")
    private PokemonCardEntity pokemon;

    @Column(name = "acquired_at")
    private LocalDateTime acquiredAt;
}
