public class Tile{
    private int leftTile;
    private int rightTile;

    //Constructor
    public Tile(int left , int right){
        if (left <= right) {
            this.leftTile = left;
            this.rightTile = right;
        } else {
            this.leftTile = right;
            this.rightTile = left;
        }
    }

    public String toString() {
        return "[" + leftTile + "|" + rightTile + "]";
    }

    public void rotate() {
        int temp = leftTile;
        leftTile = rightTile;
        rightTile = temp;
    }

    public int points() {
        return leftTile + rightTile;
    }

    public int getLeft() {
        return leftTile;
    }

    public int getRight() {
        return rightTile;
    }
}
