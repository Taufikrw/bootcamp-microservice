package org.bootcamp.productservice.repositories;

import org.bootcamp.productservice.entities.PokemonCardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PokemonCardRepository extends JpaRepository<PokemonCardEntity, String> {

}
