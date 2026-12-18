import java.util.Random;

public class Stock{
    private Tile[] tiles;
    private int max;

    public Stock(){
        tiles = new Tile[28];
        int index = 0;
        for (int i = 0; i <= 6; i++) {
            for (int j = i; j <= 6; j++) {
                tiles[index++] = new Tile(i, j);
            }
        }
        max = 28;
        shuffle();
    }

    private void shuffle() {
        Random rand = new Random();
        for (int i = max - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            Tile temp = tiles[i];
            tiles[i] = tiles[j];
            tiles[j] = temp;
        }
    }

    public Tile draw() {
        if (!isEmpty()) {
            return tiles[--max];
        }
        return null;
    }

    public boolean isEmpty() {
        return max == 0;
    }

    public String toString() {
        String result = "";
        for (int i = 0; i < max; i++) {
            result = result + tiles[i] + " ";
        }
        return result;
    }

    public static void main(String[] args) {
        Stock stock = new Stock();
        System.out.println("Synolika plakidia sto apothema:");
        System.out.println(stock);

        Tile t1 = stock.draw();
        System.out.println("\nplakidio opou drabixtike: " + t1);

        Tile t2 = stock.draw();
        System.out.println("epomeno plakidio opou drabixtike: " + t2);

        System.out.println("\nEnapominononta plakidia sto apothema:");
        System.out.println(stock);

        System.out.println("\nTravame ta ypolipa plakidia apo to apothema:");
        while (!stock.isEmpty()) {
            System.out.print(stock.draw() + " ");
        }

        System.out.println("\n\nTeleiosan ta plakidia sto apothema: " + stock.isEmpty());
    }

}
