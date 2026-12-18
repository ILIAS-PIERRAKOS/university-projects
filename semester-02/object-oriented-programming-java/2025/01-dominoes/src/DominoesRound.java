import java.util.Scanner;

public class DominoesRound {
    private Player human;
    private Player computer;
    private Stock stock;
    private Board board;

    public DominoesRound(Player human, Player computer) {
        this.human = human;
        this.computer = computer;
        stock = new Stock();
        board = new Board();
    }

    private Scanner input;

    public void playRound() {
        if (input == null) input = new Scanner(System.in);
        playRound(input);
    }

    public void playRound(Scanner scanner) {

        human.initializeHand(stock);
        computer.initializeHand(stock);

        System.out.println("\nNew round starts!");

        boolean humanPlayed, computerPlayed;
        boolean roundOver = false;

        Tile firstTile = stock.draw();
        board.addLeft(firstTile);
        System.out.println("Start with: " + firstTile + "\n");

        while (!roundOver) {
            System.out.println("Table: " + board);

            System.out.println("\nIt's " + human +" turn");
            humanPlayed = human.play(stock, board, scanner);
            if (human.emptyHand()) {
                System.out.println("Played all the tiles " + human );
                human.collectPoints(computer);
                roundOver = true;
                break;
            }

            System.out.println("\nIt's" + computer + " turn ");
            computerPlayed = computer.computerPlay(stock, board);
            if (computer.emptyHand()) {
                System.out.println("Played all the tiles " + computer);
                computer.collectPoints(human);
                roundOver = true;
                break;
            }

            if (!humanPlayed && !computerPlayed && stock.isEmpty()) {
                System.out.println("\nStock is empty!");

                int humanPoints = human.handPoints();
                int computerPoints = computer.handPoints();
                if (humanPoints == computerPoints) {
                    System.out.println("Blocked round ends in a draw.");
                } else if (humanPoints < computerPoints) {
                    System.out.println(human + " has fewer points (" + humanPoints + " < " + computerPoints + ")");
                    human.collectPoints(computer);
                } else {
                    System.out.println(computer + " has fewer points(" + computerPoints + " < " + humanPoints + ")");
                    computer.collectPoints(human);
                }
                roundOver = true;
            }
        }

        System.out.println("\nRound ended.");
        System.out.println(human + ": " + human.getPoints() + " points");
        System.out.println(computer + ": " + computer.getPoints() + " points\n");
    }
}
