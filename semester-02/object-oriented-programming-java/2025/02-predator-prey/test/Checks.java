public class Checks {
    public static void main(String[] args) {
        Grid grid = new Grid();
        AnimalSimulator simulator = new AnimalSimulator();
        simulator.populate(grid);
        int count = 0;
        for (Cell[] row : grid.getCells()) {
            for (Cell cell : row) if (!cell.isEmpty()) count++;
        }
        assert count == 105;
        for (int step = 1; step <= 100; step++) {
            simulator.moveAndBreedAnimals(step);
            for (Cell[] row : grid.getCells()) {
                for (Cell cell : row) {
                    assert cell.isEmpty() || cell.getAnimal().getCell() == cell;
                }
            }
        }
        System.out.println("Checks passed.");
    }
}
