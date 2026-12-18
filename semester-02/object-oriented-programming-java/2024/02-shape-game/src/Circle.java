public class Circle extends Shape {
    public Circle(int SquareArea) {
        super("Circle", SquareArea);
    }

    public double computeArea() {
        return 3.14 * 0.25 * getSquareArea();
    }
}
