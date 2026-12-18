public class Square extends Shape {
    public Square(int SquareArea) {
        super("Square", SquareArea);
    }

    public double computeArea() {
        return getSquareArea();
    }
}
