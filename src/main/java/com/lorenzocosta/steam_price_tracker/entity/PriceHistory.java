package com.lorenzocosta.steam_price_tracker.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class PriceHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long steamAppId;
    private String gameName;
    private Double price;
    private LocalDateTime collectedAt;

    public PriceHistory() {
    }

    public PriceHistory(Long steamAppId, String gameName, Double price) {
        this.steamAppId = steamAppId;
        this.gameName = gameName;
        this.price = price;
        this.collectedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Long getSteamAppId() {
        return steamAppId;
    }

    public String getGameName() {
        return gameName;
    }

    public Double getPrice() {
        return price;
    }

    public LocalDateTime getCollectedAt() {
        return collectedAt;
    }
}