public class Checks {
    public static void main(String[] args) {
        Board board = new Board(11);
        Player player = new Player(50);
        board.initializePlayer(player);
        Cell start = player.getCell();
        assert board.upNeighbor(start, 1) == board.getCells()[10][0];
        assert board.leftNeighbor(start, 2) == board.getCells()[0][9];
        assert board.getCells()[5][5].isDestination();
        board.createEnemies(200);
        board.moveEnemies();
        assert board.getEnemies().size() == 200;
        System.out.println("Checks passed.");
    }
}
