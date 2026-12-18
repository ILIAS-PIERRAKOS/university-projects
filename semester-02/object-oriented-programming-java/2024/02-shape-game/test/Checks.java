public class Checks {
    public static void main(String[] args) {
        ShapeGenerator generator = new ShapeGenerator(2);
        int count = 0;
        while (generator.hasShape()) {
            assert generator.nextShape() != null;
            count++;
        }
        assert count == 10;
        assert generator.nextShape() == null;
        Player player = new Player(2);
        java.util.Scanner input = new java.util.Scanner("yes yes");
        player.playShape(new Triangle(1), input);
        assert player.getPoints() == 0.5;
        player.playShape(new Triangle(1), input);
        assert player.getPoints() == 5.5;
        assert !player.isStackFull();
        System.out.println("Checks passed.");
    }
}
