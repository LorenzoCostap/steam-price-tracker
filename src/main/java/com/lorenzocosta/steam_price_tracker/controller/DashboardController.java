package com.lorenzocosta.steam_price_tracker.controller;

import com.lorenzocosta.steam_price_tracker.service.GameService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DashboardController {

    private final GameService gameService;

    public DashboardController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("games", gameService.list());
        model.addAttribute("totalGames", gameService.totalGames());
        model.addAttribute("totalHistoryRecords", gameService.totalHistoryRecords());
        model.addAttribute("lastUpdate", gameService.lastUpdate());
        return "dashboard";
    }

    @GetMapping("/game/{steamAppId}")
    public String gameDetails(@PathVariable Long steamAppId, Model model) {
        var game = gameService.findBySteamAppId(steamAppId);
        var history = gameService.history(steamAppId);

        model.addAttribute("game", game);
        model.addAttribute("history", history);
        model.addAttribute("lowestPrice", gameService.lowestPrice(steamAppId));
        model.addAttribute("highestPrice", gameService.highestPrice(steamAppId));
        model.addAttribute("maxDiscountPercentage", gameService.maxDiscountPercentage(steamAppId));

        return "game-details";
    }

    @PostMapping("/dashboard/import")
    public String importGame(@RequestParam String name) {
    gameService.importGameByName(name);
    return "redirect:/dashboard";
    }

    @PostMapping("/dashboard/update-prices")
    public String updatePrices() {
        gameService.updatePrices();
        return "redirect:/dashboard";
    }

    @PostMapping("/dashboard/delete/{steamAppId}")
    public String deleteGame(@PathVariable Long steamAppId) {
        gameService.deleteBySteamAppId(steamAppId);
        return "redirect:/dashboard";
    }
}