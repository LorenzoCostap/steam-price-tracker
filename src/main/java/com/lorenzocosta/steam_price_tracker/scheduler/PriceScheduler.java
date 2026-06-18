package com.lorenzocosta.steam_price_tracker.scheduler;

import com.lorenzocosta.steam_price_tracker.service.GameService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class PriceScheduler {

    private final GameService gameService;

    public PriceScheduler(GameService gameService) {
        this.gameService = gameService;
    }

    @Scheduled(cron = "0 0 9 * * *")
    public void updatePricesAutomatically() {
        System.out.println("Atualizando preços automaticamente...");
        gameService.updatePrices();
    }
}