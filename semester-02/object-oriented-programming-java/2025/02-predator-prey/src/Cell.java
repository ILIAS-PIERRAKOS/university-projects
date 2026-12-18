import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cell {
    private List<Cell> neighbors;
    private Animal animal;

    public Cell() {
        this.neighbors = new ArrayList<>();
        this.animal = null;
    }

    public void addNeighbor(Cell neighbor) {
        if (neighbor != null && !neighbors.contains(neighbor)) {
            neighbors.add(neighbor);
        }
    }

    public Cell getRandomEmptyNeighbor() {
        Collections.shuffle(neighbors);
        for (Cell c : neighbors) {
            if (c.isEmpty()) {
                return c;
            }
        }
        return null;
    }

    public Cell getRandomRabbitNeighbor() {
        Collections.shuffle(neighbors);
        for (Cell c : neighbors) {
            if (c.containsRabbit()) {
                return c;
            }
        }
        return null;
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
    }

    public void removeAnimal() {
        this.animal = null;
    }

    public boolean isEmpty() {
        return this.animal == null;
    }

    public boolean containsRabbit() {
        return (this.animal != null && this.animal.isRabbit());
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "_";
        } else {
            return animal.toString();
        }
    }
}
