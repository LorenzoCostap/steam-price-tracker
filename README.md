# 🎮 Steam Price Tracker

Dashboard web em **Java e Spring Boot** para acompanhar o preço de jogos da Steam. Você busca um jogo pelo nome, ele é importado da loja da Steam e, a partir daí, o sistema guarda o histórico de preços, mostra a evolução num gráfico e calcula o menor e o maior preço já registrados.

![Java](https://img.shields.io/badge/java_17-%23ED8B00.svg?style=flat&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat&logo=springboot&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-005F0F?style=flat&logo=thymeleaf&logoColor=white)
![H2](https://img.shields.io/badge/H2_Database-1E5A96?style=flat)
![Chart.js](https://img.shields.io/badge/Chart.js-F5788D?style=flat&logo=chart.js&logoColor=white)

## 📸 Telas

![Dashboard](src/main/java/com/lorenzocosta/steam_price_tracker/docs/Capturar.JPG)
![Detalhes do jogo](src/main/java/com/lorenzocosta/steam_price_tracker/docs/Capturar2.JPG)

## ✨ Funcionalidades

- **Busca por nome**: digita o jogo e o primeiro resultado da Steam é importado (com capa e preço atual)
- **Histórico de preços**: um novo registro é salvo sempre que o preço muda
- **Gráfico de evolução** na página de cada jogo (Chart.js)
- **Menor e maior preço histórico** e **economia máxima** em %
- **Atualização automática** todo dia às 9h, além de um botão para atualizar na hora
- **Dashboard** com total de jogos, registros de histórico e última atualização
- Preços em **reais**, consultados na loja brasileira (`cc=br`)
- Dados salvos localmente em H2 (arquivo), então o histórico continua entre execuções

## ▶️ Como rodar

Requisito: **Java 17+** (o Maven Wrapper já vem no projeto).

```bash
./mvnw spring-boot:run
```

No Windows: `mvnw.cmd spring-boot:run`.

Depois abra `http://localhost:8080/dashboard`. O console do banco fica em `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:file:./data/steamtracker`, usuário `sa`, sem senha).

## 🔌 API REST

| Método | Rota | Descrição |
|---|---|---|
| GET | `/games` | Lista os jogos acompanhados |
| GET | `/games/{id}` | Busca um jogo pelo id interno |
| POST | `/games/import/{appId}` | Importa um jogo pelo App ID da Steam |
| GET | `/games/steam/{appId}` | Retorna os dados crus da Steam para o jogo |
| GET | `/games/{steamAppId}/history` | Histórico de preços do jogo |
| POST | `/games/update-prices` | Atualiza os preços de todos os jogos |

## 🏗️ Estrutura

```
src/main/java/.../steam_price_tracker/
├── client/      # SteamApiClient: chamadas à Steam Store API (RestClient)
├── controller/  # DashboardController (telas) e SteamController (API REST)
├── entity/      # Game e PriceHistory
├── repository/  # Spring Data JPA
├── scheduler/   # PriceScheduler: atualização diária às 9h
└── service/     # GameService: importação, atualização e estatísticas
src/main/resources/templates/  # dashboard.html e game-details.html (Thymeleaf)
```
