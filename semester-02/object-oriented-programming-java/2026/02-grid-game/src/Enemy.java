import java.util.Random;

public class Enemy {

    private Cell cell;
    private int strength;

    private static Random random = new Random();

    public Enemy() {
        this.cell = null;
        this.strength = random.nextInt(10) + 1;
    }

    public Cell getCell() {
        return cell;
    }

    public int getStrength() {
        return strength;
    }

    public int getPower() {
        return strength;
    }

    public void setCell(Cell cell) {
        this.cell = cell;
        cell.addEnemy(this);
    }
}
