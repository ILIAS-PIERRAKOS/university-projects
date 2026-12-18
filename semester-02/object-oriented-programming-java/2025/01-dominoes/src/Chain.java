public class Chain {
    private ChainElement left;
    private ChainElement right;
    private int leftValue;
    private int rightValue;

    public Chain() {
        left = null;
        right = null;
    }

    public void insertLeft(Tile tile) {
        ChainElement newElem = new ChainElement(tile);
        if (isEmpty()) {
            right = newElem;
            left = right;
            leftValue = tile.getLeft();
            rightValue = tile.getRight();
        } else {
            newElem.next = left;
            left.prev = newElem;
            left = newElem;
            leftValue = tile.getLeft();
        }
    }

    public void insertRight(Tile tile) {
        ChainElement newElem = new ChainElement(tile);
        if (isEmpty()) {
            right = newElem;
            left = right;
            leftValue = tile.getLeft();
            rightValue = tile.getRight();
        } else {
            newElem.prev = right;
            right.next = newElem;
            right = newElem;
            rightValue = tile.getRight();
        }
    }

    public String toString() {
        String result = "";
        ChainElement current = left;
        while (current != null) {
            result = result + current.tile + " ";
            current = current.next;
        }
        return result;
    }

    public boolean isEmpty() {
        return left == null;
    }

    public int getLeftValue() {
        return leftValue;
    }

    public int getRightValue() {
        return rightValue;
    }

    public static void main(String[] args) {
        Stock stock = new Stock();
        Chain chain = new Chain();

        for (int i = 0; i < 10; i++) {
            Tile tile = stock.draw();
            if (i % 2 == 0) {
                chain.insertLeft(tile);
                System.out.println("Add left: " + tile);
            } else {
                chain.insertRight(tile);
                System.out.println("Add right: " + tile);
            }
            System.out.println("Trexousa alisida: " + chain);
        }
    }

}
