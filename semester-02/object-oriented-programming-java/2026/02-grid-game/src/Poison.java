public class Poison extends Item {

    public Poison() {
        super("Speed Poison");
    }

    @Override
    public void apply(Player player) {
        player.setSpeed(0);
    }

    @Override
    public String toString() {
        return "p";
    }
}
