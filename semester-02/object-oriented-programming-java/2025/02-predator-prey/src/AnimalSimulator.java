import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class AnimalSimulator {
    private static final int NUM_OF_RABBITS = 100;
    private static final int NUM_OF_FOXES = 5;

    private HashSet<Animal> animals;

    public AnimalSimulator() {
        animals = new HashSet<>();
    }

    public void populate(Grid grid) {
        for (int i = 0; i < NUM_OF_RABBITS; i++) {
            Rabbit rabbit = new Rabbit();
            grid.addAnimal(rabbit);
            animals.add(rabbit);
        }
        for (int i = 0; i < NUM_OF_FOXES; i++) {
            Fox fox = new Fox();
            grid.addAnimal(fox);
            animals.add(fox);
        }
    }

    public void moveAndBreedAnimals(int timeStep) {
        List<Animal> current = new ArrayList<>(animals);
        Collections.shuffle(current);

        for (Animal a : current) {
            if (!animals.contains(a)) {
                continue;
            }
            Animal result = a.move();
            if (result != null) {
                animals.remove(result);
            }
            if (animals.contains(a)) {
                Animal newborn = a.breed(timeStep);
                if (newborn != null) {
                    animals.add(newborn);
                }
            }
        }
    }

    public void printPopulations() {
        int rabbits = 0;
        int foxes = 0;
        for (Animal a : animals) {
            if (a.isRabbit()) rabbits++;
            else foxes++;
        }
        System.out.println("Rabbits: " + rabbits + " | Foxes: " + foxes);
    }
}
