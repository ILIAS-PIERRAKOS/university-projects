public class Potion extends Item {

    public Potion() {
        super("Speed Potion");
    }

    @Override
    public void apply(Player player) {
        player.setSpeed(2);
    }

    @Override
    public String toString() {
        return "p";
    }
}
