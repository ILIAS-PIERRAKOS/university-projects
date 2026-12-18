public class ChainElement {
    Tile tile;
    ChainElement next;
    ChainElement prev;

    public ChainElement(Tile tile) {
        this.tile = tile;
        this.next = null;
        this.prev = null;
    }
}
