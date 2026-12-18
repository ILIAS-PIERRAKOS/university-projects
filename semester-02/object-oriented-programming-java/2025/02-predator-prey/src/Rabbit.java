public class Rabbit extends Animal {

    @Override
    public boolean isRabbit() {
        return true;
    }

    @Override
    public boolean breedingTime(int timeStep) {
        return timeStep > 0 && timeStep % 3 == 0;
    }

    @Override
    public Animal giveBirth() {
        return new Rabbit();
    }

    @Override
    public String toString() {
        return "o";
    }
}
