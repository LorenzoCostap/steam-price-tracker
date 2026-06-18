package com.lorenzocosta.steam_price_tracker.repository;

import com.lorenzocosta.steam_price_tracker.entity.PriceHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PriceHistoryRepository extends JpaRepository<PriceHistory, Long> {
    List<PriceHistory> findBySteamAppId(Long steamAppId);
    Optional<PriceHistory> findTopByOrderByCollectedAtDesc();

    long count();
}