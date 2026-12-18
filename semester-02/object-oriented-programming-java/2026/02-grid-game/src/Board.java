import java.util.ArrayList;
import java.util.Random;

public class Board {

    private int size;
    private Cell[][] cells;
    private ArrayList<Enemy> enemies;
    private Random random;

    public Board(int size) {
        this.size = size;
        this.cells = new Cell[size][size];
        this.enemies = new ArrayList<>();
        this.random = new Random();

        createCells();

        cells[size / 2][size / 2].makeDestination();
    }

    private void createCells() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                cells[row][col] = new Cell(row, col);
            }
        }
    }

    public void createEnemies(int numberOfEnemies) {
        for (int i = 0; i < numberOfEnemies; i++) {
            Enemy enemy = new Enemy();

            int row = random.nextInt(size);
            int col = random.nextInt(size);

            Cell randomCell = cells[row][col];

            enemy.setCell(randomCell);
            enemies.add(enemy);
        }
    }

    public void createItems() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {

                int choice = random.nextInt(4);

                if (choice == 0) {
                    cells[row][col].setItem(new Elixir());
                } else if (choice == 1) {
                    cells[row][col].setItem(new Potion());
                } else if (choice == 2) {
                    cells[row][col].setItem(new Poison());
                } else {
                    cells[row][col].setItem(null);
                }
            }
        }
    }

    public void initializePlayer(Player player) {
        player.setCell(cells[0][0]);
    }

    public Cell upNeighbor(Cell cell, int delta) {
        int[] position = cell.getPosition();

        int row = position[0];
        int col = position[1];

        int newRow = (size + row - delta) % size;

        return cells[newRow][col];
    }

    public Cell downNeighbor(Cell cell, int delta) {
        int[] position = cell.getPosition();

        int row = position[0];
        int col = position[1];

        int newRow = (row + delta) % size;

        return cells[newRow][col];
    }

    public Cell leftNeighbor(Cell cell, int delta) {
        int[] position = cell.getPosition();

        int row = position[0];
        int col = position[1];

        int newCol = (size + col - delta) % size;

        return cells[row][newCol];
    }

    public Cell rightNeighbor(Cell cell, int delta) {
        int[] position = cell.getPosition();

        int row = position[0];
        int col = position[1];

        int newCol = (col + delta) % size;

        return cells[row][newCol];
    }

    public Cell randomNeighbor(Cell cell) {
        int choice = random.nextInt(4);

        if (choice == 0) {
            return upNeighbor(cell, 1);
        } else if (choice == 1) {
            return downNeighbor(cell, 1);
        } else if (choice == 2) {
            return leftNeighbor(cell, 1);
        } else {
            return rightNeighbor(cell, 1);
        }
    }

    public void moveEnemies() {
        for (Enemy enemy : enemies) {
            Cell oldCell = enemy.getCell();
            Cell newCell = randomNeighbor(oldCell);

            oldCell.removeEnemy(enemy);
            enemy.setCell(newCell);
        }
    }

    public void removeEnemies(ArrayList<Enemy> enemiesToRemove) {
        for (Enemy enemy : enemiesToRemove) {
            enemies.remove(enemy);
        }
    }

    public int getSize() {
        return size;
    }

    public Cell[][] getCells() {
        return cells;
    }

    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                result.append(cells[row][col].toString());
            }

            result.append("\n");
        }

        return result.toString();
    }
}
