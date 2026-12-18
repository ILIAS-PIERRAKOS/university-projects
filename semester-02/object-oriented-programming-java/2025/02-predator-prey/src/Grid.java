import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Grid {
    public static final int SIZE = 20;
    private Cell[][] cells;

    public Grid() {
        cells = new Cell[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                cells[i][j] = new Cell();
            }
        }
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (i > 0) {
                    cells[i][j].addNeighbor(cells[i-1][j]);
                    cells[i-1][j].addNeighbor(cells[i][j]);
                }
                if (j > 0) {
                    cells[i][j].addNeighbor(cells[i][j-1]);
                    cells[i][j-1].addNeighbor(cells[i][j]);
                }
            }
        }
    }

    public void addAnimal(Animal animal) {
        List<Cell> emptyCells = new ArrayList<>();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (cells[i][j].isEmpty()) {
                    emptyCells.add(cells[i][j]);
                }
            }
        }
        if (emptyCells.isEmpty()) {
            return; // no space available
        }
        Collections.shuffle(emptyCells);
        Cell chosen = emptyCells.get(0);
        chosen.setAnimal(animal);
        animal.setCell(chosen);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                sb.append(cells[i][j].toString());
                if (j < SIZE - 1) sb.append(" ");
            }
            sb.append(System.lineSeparator());
        }
        return sb.toString();
    }

    public Cell[][] getCells() {
        return cells;
    }
}
