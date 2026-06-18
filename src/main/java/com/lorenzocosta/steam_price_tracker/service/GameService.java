package com.lorenzocosta.steam_price_tracker.service;

import com.lorenzocosta.steam_price_tracker.client.SteamApiClient;
import com.lorenzocosta.steam_price_tracker.entity.Game;
import com.lorenzocosta.steam_price_tracker.entity.PriceHistory;
import com.lorenzocosta.steam_price_tracker.repository.GameRepository;
import com.lorenzocosta.steam_price_tracker.repository.PriceHistoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final SteamApiClient steamApiClient;
    private final PriceHistoryRepository priceHistoryRepository;

    public GameService(GameRepository gameRepository,
                       SteamApiClient steamApiClient,
                       PriceHistoryRepository priceHistoryRepository) {
        this.gameRepository = gameRepository;
        this.steamApiClient = steamApiClient;
        this.priceHistoryRepository = priceHistoryRepository;
    }

    public Game create(Game game) {
        return gameRepository.save(game);
    }

    public List<Game> list() {
        return gameRepository.findAll();
    }

    public Game findById(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jogo não encontrado"));
    }

    public Map getSteamGame(Long appId) {
        return steamApiClient.getGameDetails(appId);
    }

    public List<PriceHistory> history(Long steamAppId) {
        return priceHistoryRepository.findBySteamAppId(steamAppId);
    }

    public Game importGame(Long appId) {

        var existingGame = gameRepository.findBySteamAppId(appId);

        if (existingGame.isPresent()) {
            return existingGame.get();
        }

        Map response = steamApiClient.getGameDetails(appId);
        Map gameData = (Map) response.get(appId.toString());

        Boolean success = (Boolean) gameData.get("success");

        if (!success) {
            throw new RuntimeException("Jogo não encontrado");
        }

        Map data = (Map) gameData.get("data");

        Game game = new Game();
        game.setSteamAppId(appId);
        game.setName((String) data.get("name"));
        game.setCurrentPrice(extractPrice(data));
        game.setImageUrl((String)data.get("header_image"));

        Game savedGame = gameRepository.save(game);

        PriceHistory history = new PriceHistory(
                savedGame.getSteamAppId(),
                savedGame.getName(),
                savedGame.getCurrentPrice()
        );

        priceHistoryRepository.save(history);

        return savedGame;
    }

    public void updatePrices() {

        List<Game> games = gameRepository.findAll();

        for (Game game : games) {

            Map response = steamApiClient.getGameDetails(game.getSteamAppId());
            Map gameData = (Map) response.get(game.getSteamAppId().toString());

            Boolean success = (Boolean) gameData.get("success");

            if (!success) {
                continue;
            }

            Map data = (Map) gameData.get("data");

            double newPrice = extractPrice(data);

            if (!game.getCurrentPrice().equals(newPrice)) {

            game.setCurrentPrice(newPrice);
            gameRepository.save(game);

            PriceHistory history = new PriceHistory(
            game.getSteamAppId(),
            game.getName(),
            newPrice
      );

      priceHistoryRepository.save(history);
}
        }
    }

    private double extractPrice(Map data) {

        Map priceOverview = (Map) data.get("price_overview");

        if (priceOverview != null) {
            Number finalPrice = (Number) priceOverview.get("final");

            if (finalPrice != null) {
                return finalPrice.doubleValue() / 100.0;
            }
        }

        List packageGroups = (List) data.get("package_groups");

        if (packageGroups != null && !packageGroups.isEmpty()) {

            Map firstGroup = (Map) packageGroups.get(0);
            List subs = (List) firstGroup.get("subs");

            if (subs != null && !subs.isEmpty()) {

                Map firstSub = (Map) subs.get(0);
                Number price =
                        (Number) firstSub.get("price_in_cents_with_discount");

                if (price != null) {
                    return price.doubleValue() / 100.0;
                }
            }
        }

        return 0.0;
    }
        public Game findBySteamAppId(Long steamAppId) {
        return gameRepository.findBySteamAppId(steamAppId)
                .orElseThrow(() -> new RuntimeException("Jogo não encontrado"));
    }

    public void deleteBySteamAppId(Long steamAppId) {
        var game = gameRepository.findBySteamAppId(steamAppId)
                .orElseThrow(() -> new RuntimeException("Jogo não encontrado"));

        gameRepository.delete(game);
    }

    public long totalGames() {
        return gameRepository.count();
    }

    public long totalHistoryRecords() {
        return priceHistoryRepository.count();
    }

    public PriceHistory lastUpdate(){
        return priceHistoryRepository
                .findTopByOrderByCollectedAtDesc()
                .orElse(null);
    }
    public Double lowestPrice(Long steamAppId) {
    return priceHistoryRepository.findBySteamAppId(steamAppId)
            .stream()
            .map(PriceHistory::getPrice)
            .min(Double::compareTo)
            .orElse(0.0);
}

public Double highestPrice(Long steamAppId) {
    return priceHistoryRepository.findBySteamAppId(steamAppId)
            .stream()
            .map(PriceHistory::getPrice)
            .max(Double::compareTo)
            .orElse(0.0);
}
public Double maxDiscountPercentage(Long steamAppId){
    Double lowest = lowestPrice(steamAppId);
    Double highest = highestPrice(steamAppId);

    if (highest == null  || highest == 0.0){
        return 0.0;
    }
    return ((highest - lowest) / highest)*100;
}
public Game importGameByName(String name) {
    Map response = steamApiClient.searchGame(name);

    List items = (List) response.get("items");

    if (items == null || items.isEmpty()) {
        throw new RuntimeException("Nenhum jogo encontrado");
    }

    Map firstItem = (Map) items.get(0);

    Number appId = (Number) firstItem.get("id");

    return importGame(appId.longValue());
}
}