public abstract class Animal {
    protected Cell cell;

    public abstract boolean isRabbit();

    public abstract boolean breedingTime(int timeStep);

    public abstract Animal giveBirth();

    public Cell getCell() {
        return cell;
    }

    public void setCell(Cell cell) {
        this.cell = cell;
    }

    public void die() {
        if (cell != null) {
            cell.removeAnimal();
            cell = null;
        }
    }

    public Animal move() {
        Cell dest = cell.getRandomEmptyNeighbor();
        if (dest != null) {
            cell.removeAnimal();
            dest.setAnimal(this);
            this.cell = dest;
        }
        return null;
    }

    public Animal breed(int timeStep) {
        if (breedingTime(timeStep)) {
            Cell birthCell = cell.getRandomEmptyNeighbor();
            if (birthCell != null) {
                Animal youngster = giveBirth();
                birthCell.setAnimal(youngster);
                youngster.setCell(birthCell);
                return youngster;
            }
        }
        return null;
    }
}
