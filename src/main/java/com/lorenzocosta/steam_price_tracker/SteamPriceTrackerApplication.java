package com.lorenzocosta.steam_price_tracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SteamPriceTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SteamPriceTrackerApplication.class, args);
    }
}