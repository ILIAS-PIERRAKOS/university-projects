import java.util.ArrayList;

public class Cell {

    private int[] position;
    private Player player;
    private ArrayList<Enemy> enemies;
    private Item item;
    private boolean destination;

    public Cell(int row, int col) {
        this.position = new int[2];
        this.position[0] = row;
        this.position[1] = col;

        this.player = null;
        this.enemies = new ArrayList<>();
        this.item = null;
        this.destination = false;
    }

    public int[] getPosition() {
        return position;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void removePlayer() {
        this.player = null;
    }

    public void addEnemy(Enemy enemy) {
        enemies.add(enemy);
    }

    public void removeEnemy(Enemy enemy) {
        enemies.remove(enemy);
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public void makeDestination() {
        this.destination = true;
    }

    public boolean isDestination() {
        return destination;
    }

    private int getTotalEnemyPower() {
        int totalPower = 0;

        for (Enemy enemy : enemies) {
            totalPower += enemy.getPower();
        }

        return totalPower;
    }

    public void display() {
        System.out.println("Cell at position [" + position[0] + "," + position[1] + "]");
        System.out.println("\tTotal enemy strength = " + getTotalEnemyPower());

        if (item != null) {
            item.display();
        }
    }

    public ArrayList<Enemy> cellPlay() {

        if (player != null && item != null) {
            item.apply(player);
            item = null;
        }

        ArrayList<Enemy> oldEnemies = enemies;

        if (player != null) {
            for (Enemy enemy : oldEnemies) {
                player.fight(enemy);
            }
        }

        enemies = new ArrayList<>();

        return oldEnemies;
    }

    @Override
    public String toString() {
        String itemString;

        if (item != null) {
            itemString = item.toString();
        } else {
            itemString = "_";
        }

        String playerString;

        if (destination) {
            playerString = "X";
        } else if (player != null) {
            playerString = player.toString();
        } else {
            playerString = "_";
        }

        return "[" + enemies.size() + "," + itemString + "," + playerString + "]";
    }
}
