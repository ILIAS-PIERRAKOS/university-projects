import java.util.ArrayList;

public class CollectedCards {
    private ArrayList<Card> cards;

    public CollectedCards() {
        this.cards = new ArrayList<>();
    }

    public CollectedCards(ArrayList<Card> cards) {
        this.cards = cards;
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public boolean isXeri() {
        return cards.size() == 2 && cards.get(0).equals(cards.get(1));
    }

    public boolean isXeriWithJacks() {
        return isXeri() && cards.get(0).isJack();
    }

    public ArrayList<Card> getCards() {
        return cards;
    }
}
