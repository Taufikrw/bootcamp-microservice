package org.bootcamp.productservice.repositories;

import org.bootcamp.productservice.entities.TradeHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TradeHistoryRepository extends JpaRepository<TradeHistoryEntity, Long> {
}
