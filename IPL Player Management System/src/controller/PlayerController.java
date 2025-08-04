package controller;

import model.Player;
import java.util.ArrayList;
import java.util.List;

public class PlayerController {
    private List<Player> players;

    public PlayerController() {
        players = new ArrayList<>();
    }

    public void addPlayer(int id, String name, String team, String role, int runs, int wickets) {
        Player player = new Player(id, name, team, role, runs, wickets);
        players.add(player);
    }

    public boolean updatePlayerStats(int id, int runs, int wickets) {
        for (Player player : players) {
            if (player.getId() == id) {
                player.updateStats(runs, wickets);
                return true;
            }
        }
        return false;
    }

    public Player getPlayerById(int id) {
        for (Player player : players) {
            if (player.getId() == id) {
                return player;
            }
        }
        return null;
    }

    public List<Player> getPlayersByTeam(String team) {
        List<Player> teamPlayers = new ArrayList<>();
        for (Player player : players) {
            if (player.getTeam().equalsIgnoreCase(team)) {
                teamPlayers.add(player);
            }
        }
        return teamPlayers;
    }

    public Player getTopScorer() {
        if (players.isEmpty()) return null;
        Player topScorer = players.get(0);
        for (Player player : players) {
            if (player.getRuns() > topScorer.getRuns()) {
                topScorer = player;
            }
        }
        return topScorer;
    }

    public Player getTopWicketTaker() {
        if (players.isEmpty()) return null;
        Player topWicketTaker = players.get(0);
        for (Player player : players) {
            if (player.getWickets() > topWicketTaker.getWickets()) {
                topWicketTaker = player;
            }
        }
        return topWicketTaker;
    }
}
