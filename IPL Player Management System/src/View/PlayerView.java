package View;

import model.Player;
import java.util.List;

public class PlayerView {

    public void displayPlayer(Player player) {
        System.out.println("Player ID: " + player.getId());
        System.out.println("Name: " + player.getName());
        System.out.println("Team: " + player.getTeam());
        System.out.println("Role: " + player.getRole());
        System.out.println("Runs: " + player.getRuns());
        System.out.println("Wickets: " + player.getWickets());
        System.out.println("---------------------------");
    }

    public void displayTeamRoster(List<Player> players, String team) {
        System.out.println("Roster for Team: " + team);
        for (Player p : players) {
            if (p.getTeam().equalsIgnoreCase(team)) {
                displayPlayer(p);
            }
        }
        System.out.println("===========================");
    }

    public void displayTopScorer(Player player) {
        System.out.println("Top Scorer:");
        displayPlayer(player);
    }

    public void displayTopWicketTaker(Player player) {
        System.out.println("Top Wicket Taker:");
        displayPlayer(player);
    }
}
