import java.util.ArrayList;

public class Hand {
    private ArrayList<Tile> tiles;

    public Hand() {
        tiles = new ArrayList<>();
    }

    public void add(Tile tile) {
        tiles.add(tile);
    }

    public Tile getTile(int index) {
        if (index >= 0 && index < tiles.size()) {
            return tiles.remove(index);
        }
        return null;
    }

    public boolean canPlay(Board board) {
        for (Tile tile : tiles) {
            if (board.match(tile)) return true;
        }
        return false;
    }

    public Tile getBestTile(Board board) {
        Tile best = null;
        int maxPoints = -1;

        for (Tile tile : tiles) {
            if (board.match(tile)) {
                if (tile.points() > maxPoints) {
                    best = tile;
                    maxPoints = tile.points();
                }
            }
        }
        if (best != null) {
            tiles.remove(best);
        }
        return best;
    }

    public String toString() {
        String result = "";
        for (int i = 0; i < tiles.size(); i++) {
            result = result + i + ": " + tiles.get(i).toString() + "  ";
        }
        return result;
    }

    public boolean isEmpty() {
        return tiles.isEmpty();
    }

    public int points() {
        int totalPoints = 0;
        for (Tile tile : tiles) {
            totalPoints += tile.points();
        }
        return totalPoints;
    }

}
