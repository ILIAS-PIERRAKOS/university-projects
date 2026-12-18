import java.util.Random;

public class Elixir extends Item {

    private int boost;

    private static Random random = new Random();

    public Elixir() {
        super("Strength Elixir");
        this.boost = random.nextInt(10) + 1;
    }

    @Override
    public void apply(Player player) {
        player.increaseStrength(boost);
    }

    @Override
    public void display() {
        super.display();
        System.out.println("\tboost = " + boost);
    }

    @Override
    public String toString() {
        return "e";
    }
}
