package Controller;

import Model.Player;
import View.PlayerView;
import java.util.ArrayList;
import java.util.List;

public class PlayerController {
    private List<Player> players = new ArrayList<>();
    private PlayerView view = new PlayerView();

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void updateRuns(int id, int runs) {
        for (Player p : players) {
            if (p.getId() == id) {
                p.setRuns(runs);
            }
        }
    }

    public void updateWickets(int id, int wickets) {
        for (Player p : players) {
            if (p.getId() == id) {
                p.setWickets(wickets);
            }
        }
    }

    public void showAllPlayers() {
        for (Player p : players) {
            view.displayPlayer(p);
        }
    }

    public void showTeamRoster(String team) {
        view.displayTeamRoster(players, team);
    }

    public void showTopScorer() {
        Player top = null;
        for (Player p : players) {
            if (top == null || p.getRuns() > top.getRuns()) {
                top = p;
            }
        }
        if (top != null)
            System.out.println("\nTop Scorer: " + top.getName() + " (" + top.getRuns() + " runs)");
    }

    public void showTopWicketTaker() {
        Player top = null;
        for (Player p : players) {
            if (top == null || p.getWickets() > top.getWickets()) {
                top = p;
            }
        }
        if (top != null)
            System.out.println("Top Wicket Taker: " + top.getName() + " (" + top.getWickets() + " wickets)");
    }
}
