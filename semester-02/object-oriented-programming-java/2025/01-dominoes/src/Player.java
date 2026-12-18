import java.util.Scanner;
import java.util.Random;

public class Player {
    private String name;
    private int points;
    private Hand hand;

    public Player(String name) {
        this.name = name;
        this.points = 0;
    }

    public void initializeHand(Stock stock) {
        hand = new Hand();
        for (int i = 0; i < 7; i++) {
            hand.add(stock.draw());
        }
    }

    public void printHand() {
        System.out.println(name + " Hand: " + hand);
    }

    private Tile draw(Stock stock, Board board) {
        while (!stock.isEmpty()) {
            Tile tile = stock.draw();
            if (board.match(tile)) return tile;
            hand.add(tile);
        }
        return null;
    }

    private boolean placeTile(Tile tile, Board board, Scanner scanner) {
        boolean left = board.matchLeft(tile);
        if (board.matchBoth(tile)) {
            String side;
            do {
                System.out.print("Place " + tile + " on left or right (l/r)? ");
                side = scanner.next();
            } while (!side.equalsIgnoreCase("l") && !side.equalsIgnoreCase("r"));
            left = side.equalsIgnoreCase("l");
        }
        if (left) board.addLeft(tile);
        else board.addRight(tile);
        return true;
    }

    public boolean play(Stock stock, Board board, Scanner scanner) {
        printHand();
        while (true) {
            System.out.print("Choose tile position to play otherwise -1 to pass: ");
            if (!scanner.hasNextInt()) {
                scanner.next();
                continue;
            }
            int choice = scanner.nextInt();

            if (choice == -1) {
                if (hand.canPlay(board)) {
                    System.out.println("Play a matching tile first.");
                    continue;
                }
                Tile drawn = draw(stock, board);
                if (drawn == null) {
                    System.out.println("No playable tile found.");
                    return false;
                } else {
                    return placeTile(drawn, board, scanner);
                }
            } else {
                Tile tile = hand.getTile(choice);
                if (tile == null || !board.match(tile)) {
                    System.out.println("Invalid selection or does not match.");
                    if (tile != null) hand.add(tile);
                    printHand();
                } else {
                    return placeTile(tile, board, scanner);
                }
            }
        }
    }

    public boolean computerPlay(Stock stock, Board board) {
        System.out.println("\n" + name + " Computer:");
        System.out.println("Hand: " + hand);

        Tile tile = hand.getBestTile(board);

        if (tile == null) {
            tile = draw(stock, board);
            if (tile == null) {
                System.out.println("Computer can't play.");
                return false;
            }
        }

        boolean both = board.matchBoth(tile);
        if (both) {
            if (new Random().nextBoolean()) board.addLeft(tile);
            else board.addRight(tile);
        } else if (board.matchLeft(tile)) board.addLeft(tile);
        else board.addRight(tile);

        System.out.println("Played the tile: " + tile);
        return true;
    }

    public boolean emptyHand() {
        return hand.isEmpty();
    }

    public int handPoints() {
        return hand.points();
    }

    public void collectPoints(Player other) {
        this.points += other.handPoints();
    }

    public String toString() {
        return name;
    }

    public int getPoints() {
        return points;
    }

}
