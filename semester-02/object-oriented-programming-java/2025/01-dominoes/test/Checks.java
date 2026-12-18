public class Checks {
    public static void main(String[] args) {
        Stock stock = new Stock();
        int count = 0;
        while (stock.draw() != null) count++;
        assert count == 28;
        Board board = new Board();
        board.addLeft(new Tile(2, 4));
        board.addLeft(new Tile(2, 5));
        board.addRight(new Tile(1, 4));
        assert board.toString().equals("[5|2] [2|4] [4|1]");
        assert board.matchLeft(new Tile(5, 5));
        assert board.matchRight(new Tile(1, 1));
        assert !board.match(new Tile(2, 4));
        Hand hand = new Hand();
        hand.add(new Tile(1, 2));
        hand.add(new Tile(5, 6));
        assert hand.getBestTile(board).points() == 11;
        System.out.println("Checks passed.");
    }
}
