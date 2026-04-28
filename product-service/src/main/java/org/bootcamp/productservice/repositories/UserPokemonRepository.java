package org.bootcamp.productservice.repositories;

import org.bootcamp.productservice.entities.UserPokemonEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserPokemonRepository extends JpaRepository<UserPokemonEntity, Long> {
    long countByUserId(Long userId);

    List<UserPokemonEntity> findByUserId(Long userId);

    List<UserPokemonEntity> findByUserIdAndPokemonRarityIgnoreCase(Long userId, String rarity);

    Optional<UserPokemonEntity> findFirstByUserIdAndPokemonId(Long userId, String pokemonId);
}
