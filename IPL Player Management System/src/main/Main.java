package main;

import controller.PlayerController;
import model.Player;
import View.PlayerView;

public class Main {
    public static void main(String[] args) {
        PlayerController controller = new PlayerController();
        PlayerView view = new PlayerView();

        // Adding players
        controller.addPlayer(1, "Virat Kohli", "RCB", "Batsman", 1500, 0);
        controller.addPlayer(2, "Jasprit Bumrah", "MI", "Bowler", 100, 85);
        controller.addPlayer(3, "MS Dhoni", "CSK", "Wicketkeeper", 1200, 5);

        // Updating player stats
        controller.updatePlayerStats(1, 75, 0);
        controller.updatePlayerStats(2, 0, 3);

        // Display individual player
        Player player = controller.getPlayerById(1);
        if (player != null) {
            view.displayPlayer(player);
        }

        // Display team roster
        view.displayTeamRoster(controller.getPlayersByTeam("RCB"), "RCB");

        // Display top scorer
        Player topScorer = controller.getTopScorer();
        if (topScorer != null) {
            view.displayTopScorer(topScorer);
        }

        // Display top wicket taker
        Player topWicketTaker = controller.getTopWicketTaker();
        if (topWicketTaker != null) {
            view.displayTopWicketTaker(topWicketTaker);
        }
    }
}
