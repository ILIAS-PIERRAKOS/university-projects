import java.util.Scanner;

public class Simulation {
    private static final int SIMULATION_STEPS = 1000;

    public static void main(String[] args) {
        Grid grid = new Grid();
        AnimalSimulator simulator = new AnimalSimulator();
        simulator.populate(grid);

        System.out.println("Press Enter to start the simulation...");
        Scanner scanner = new Scanner(System.in);
        scanner.nextLine();

        for (int step = 1; step <= SIMULATION_STEPS; step++) {
            System.out.println("Step " + step + ":");
            System.out.println(grid.toString());
            simulator.printPopulations();
            simulator.moveAndBreedAnimals(step);

            System.out.println("Press Enter for next step...");
            scanner.nextLine();
        }

        scanner.close();
    }
}
