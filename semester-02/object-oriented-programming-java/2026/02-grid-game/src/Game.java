import java.util.ArrayList;

public class Game {

    private Board board;
    private Player player;

    public Game(int size, int numberOfEnemies) {
        this.board = new Board(size);
        this.player = new Player(50);

        board.createItems();
        board.createEnemies(numberOfEnemies);
        board.initializePlayer(player);
    }

    public void play() {

        System.out.println(board);

        while (true) {

            player.getCell().display();

            ArrayList<Enemy> defeatedEnemies = player.getCell().cellPlay();

            board.removeEnemies(defeatedEnemies);

            board.moveEnemies();

            if (player.isDead()) {
                System.out.println(board);
                System.out.println("The player lost.");
                break;
            }

            System.out.println(board);

            player.display();

            Cell newCell = player.move(board);

            if (newCell.isDestination()) {
                System.out.println(board);
                System.out.println("The player won.");
                break;
            }
        }
    }

    public static void main(String[] args) {
        Game game = new Game(11, 200);
        game.play();
    }
}
