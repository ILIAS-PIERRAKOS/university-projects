public class Fox extends Animal {
    private int stepsSinceMeal;

    public Fox() {
        this.stepsSinceMeal = 0;
    }

    @Override
    public boolean isRabbit() {
        return false;
    }

    @Override
    public boolean breedingTime(int timeStep) {
        return timeStep > 0 && timeStep % 8 == 0;
    }

    @Override
    public Animal giveBirth() {
        return new Fox();
    }

    @Override
    public String toString() {
        return "X";
    }

    @Override
    public Animal move() {
        Cell rabbitCell = cell.getRandomRabbitNeighbor();
        if (rabbitCell != null) {
            Animal eaten = rabbitCell.getAnimal();
            eaten.die();
            cell.removeAnimal();
            rabbitCell.setAnimal(this);
            this.cell = rabbitCell;
            this.stepsSinceMeal = 0;
            return eaten;
        } else {
            this.stepsSinceMeal++;
            if (this.stepsSinceMeal >= 3) {
                this.die();
                return this;
            } else {
                super.move();
                return null;
            }
        }
    }
}
