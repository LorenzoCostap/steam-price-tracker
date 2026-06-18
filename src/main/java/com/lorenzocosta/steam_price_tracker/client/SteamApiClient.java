package com.lorenzocosta.steam_price_tracker.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
public class SteamApiClient {

    private final RestClient restClient;

    public SteamApiClient() {
        this.restClient = RestClient.builder()
                .baseUrl("https://store.steampowered.com")
                .build();
    }

    public Map getGameDetails(Long appId) {
        return restClient.get()
                .uri("/api/appdetails?appids={appId}&cc=br&l=portuguese", appId)
                .retrieve()
                .body(Map.class);
    }
    public Map searchGame(String term){
        return restClient.get()
        .uri("/api/storesearch/?term={term}&cc=br&l=portuguese", term)
        .retrieve()
        .body(Map.class);
    }
}