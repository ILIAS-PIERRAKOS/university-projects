import java.util.ArrayList;

public class Pile {
    private ArrayList<Card> cards;
    private Card topCard;

    // Constructor
    public Pile() {
        this.cards = new ArrayList<>();
        this.topCard = null;
    }

    // Methods
    public void fill(CardStack cardStack) {
        for (int i = 0; i < 4; i++) {
            Card card = cardStack.draw();
            cards.add(card);
            topCard = card;
        }
    }

    public CollectedCards drop(Card card) {
        boolean capture = topCard != null && (card.equals(topCard) || card.isJack());
        cards.add(card);
        if (!capture) {
            topCard = card;
            return new CollectedCards();
        }
        CollectedCards captured = new CollectedCards(cards);
        cards = new ArrayList<>();
        topCard = null;
        return captured;
    }

    public Card getTopCard() {
        return topCard;
    }

    public void printTopCard() {
        if (topCard != null) {
            System.out.println(topCard.toString());
        } else {
            System.out.println("-");
        }
    }

    public String toString() {
        if (cards.size() != 0) {
            String result = "";
            for (Card card : cards) {
                result += card.toString() + " ";
            }
            return result.trim();
        } else {
            return "-";
        }
    }
}
