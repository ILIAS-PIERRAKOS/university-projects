import java.util.Random;

public class Board{
    private Chain chain;

    public Board() {
        chain = new Chain();
    }

    public boolean matchLeft(Tile tile) {
        if (isEmpty()) {
            return true;
        }
        int left = chain.getLeftValue();
        return tile.getLeft() == left || tile.getRight() == left;
    }

    public boolean matchRight(Tile tile) {
        if (isEmpty()) {
            return true;
        }
        int right = chain.getRightValue();
        return tile.getLeft() == right || tile.getRight() == right;
    }

    public boolean matchBoth(Tile tile) {
        return matchLeft(tile) && matchRight(tile);
    }

    public boolean match(Tile tile) {
        return matchLeft(tile) || matchRight(tile);
    }

    public void addLeft(Tile tile) {
        if (!isEmpty()) {
            int left = chain.getLeftValue();
            if (tile.getRight() != left) {
                tile.rotate();
            }
        }
        chain.insertLeft(tile);
    }

    public void addRight(Tile tile) {
        if (!isEmpty()) {
            int right = chain.getRightValue();
            if (tile.getLeft() != right) {
                tile.rotate();
            }
        }
        chain.insertRight(tile);
    }

    @Override
    public String toString() {
        return chain.toString().trim();
    }

    public boolean isEmpty() {
        return chain.isEmpty();
    }

    public static void main(String[] args) {
        Stock stock = new Stock();
        Board board = new Board();
        Random rand = new Random();

        System.out.println("Proto plakidio:");
        Tile first = stock.draw();
        board.addLeft(first);
        System.out.println(board + "\n");

        while (!stock.isEmpty()) {
            Tile tile = stock.draw();
            System.out.println("Trabixtike: " + tile);

            if (board.matchBoth(tile)) {
                if (rand.nextBoolean()) {
                    board.addLeft(tile);
                    System.out.println("Prostethike aristera.");
                } else {
                    board.addRight(tile);
                    System.out.println("Prostethike deksia.");
                }
            } else if (board.matchLeft(tile)) {
                board.addLeft(tile);
                System.out.println("Prostethike aristera.");
            } else if (board.matchRight(tile)) {
                board.addRight(tile);
                System.out.println("Prostethike deksia.");
            } else {
                System.out.println("Den tairiazei , agnoeitai.");
            }

            System.out.println("Trexon trapezi: " + board + "\n");
        }
    }

}
