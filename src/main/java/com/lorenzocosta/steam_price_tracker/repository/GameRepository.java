package com.lorenzocosta.steam_price_tracker.repository;

import com.lorenzocosta.steam_price_tracker.entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GameRepository extends JpaRepository<Game, Long> {

    Optional<Game> findBySteamAppId(Long steamAppId);

}