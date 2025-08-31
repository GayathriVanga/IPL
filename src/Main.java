import Controller.PlayerController;
import Model.Player;

public class Main {
    public static void main(String[] args) {
        PlayerController controller = new PlayerController();

        Player p1 = new Player(1, "Virat Kohli", "RCB", "Batsman", 6000, 4);
        Player p2 = new Player(2, "MS Dhoni", "CSK", "Wicketkeeper", 4500, 0);
        Player p3 = new Player(3, "Jasprit Bumrah", "MI", "Bowler", 300, 150);

        controller.addPlayer(p1);
        controller.addPlayer(p2);
        controller.addPlayer(p3);

        controller.showAllPlayers();
        controller.showTeamRoster("RCB");
        controller.showTopScorer();
        controller.showTopWicketTaker();
    }
}
