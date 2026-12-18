import java.util.Scanner;

public class Player {

    private Cell cell;
    private int strength;
    private int speed;

    private static Scanner scanner = new Scanner(System.in);

    public Player(int strength) {
        this.cell = null;
        this.strength = strength;
        this.speed = 1;
    }

    public Cell getCell() {
        return cell;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void increaseStrength(int boost) {
        this.strength += boost;
    }

    public boolean isDead() {
        return strength < 0;
    }

    public void setCell(Cell newCell) {
        if (this.cell != null) {
            this.cell.removePlayer();
        }

        this.cell = newCell;
        newCell.setPlayer(this);
    }

    public void fight(Enemy enemy) {
        this.strength -= enemy.getPower();
    }

    public Cell move(Board board) {

        if (speed == 0) {
            System.out.println("Player cannot move because speed is 0.");
            speed = 1;
            return cell;
        }

        System.out.println("Where do you want to move?");
        System.out.print("Up (u), Down (d), Left (l), Right (r), No move (n): ");

        String direction = scanner.nextLine().trim().toLowerCase();

        Cell newCell = cell;

        if (direction.equals("u")) {
            newCell = board.upNeighbor(cell, speed);
        } else if (direction.equals("d")) {
            newCell = board.downNeighbor(cell, speed);
        } else if (direction.equals("l")) {
            newCell = board.leftNeighbor(cell, speed);
        } else if (direction.equals("r")) {
            newCell = board.rightNeighbor(cell, speed);
        } else if (direction.equals("n") || direction.equals("s")) {
            newCell = cell;
        } else {
            System.out.println("Invalid direction. Player stays in the same cell.");
            newCell = cell;
        }

        setCell(newCell);

        speed = 1;

        return newCell;
    }

    public void display() {
        System.out.println("Player:");
        System.out.println("\tstrength = " + strength + ",");
        System.out.println("\tspeed = " + speed);
    }

    @Override
    public String toString() {
        return "*";
    }
}
