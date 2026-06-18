package com.lorenzocosta.steam_price_tracker.controller;

import com.lorenzocosta.steam_price_tracker.entity.Game;
import com.lorenzocosta.steam_price_tracker.entity.PriceHistory;
import com.lorenzocosta.steam_price_tracker.service.GameService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/games")
public class SteamController {

    private final GameService gameService;

    public SteamController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping
    public Game create(@RequestBody Game game) {
        return gameService.create(game);
    }

    @GetMapping
    public List<Game> list() {
        return gameService.list();
    }

    @GetMapping("/steam/{appId}")
    public Map getSteamGame(@PathVariable Long appId) {
        return gameService.getSteamGame(appId);
    }

    @PostMapping("/import/{appId}")
    public Game importGame(@PathVariable Long appId) {
        return gameService.importGame(appId);
    }

    @PostMapping("/update-prices")
    public String updatePrices() {
        gameService.updatePrices();
        return "Preços atualizados com sucesso!";
    }

    @GetMapping("/{steamAppId}/history")
    public List<PriceHistory> history(@PathVariable Long steamAppId) {
        return gameService.history(steamAppId);
    }

    @GetMapping("/{id}")
    public Game findById(@PathVariable Long id) {
        return gameService.findById(id);
    }
}