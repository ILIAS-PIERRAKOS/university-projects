public class Checks {
    public static void main(String[] args) {
        CardStack deck = new CardStack(6);
        int count = 0;
        while (deck.draw() != null) count++;
        assert count == 312;
        Card low = new Card("H", 2);
        Card high = new Card("S", 4);
        assert new Card("C", 3).between(new Card[]{low, high});
        assert !low.between(new Card[]{low, high});
        Pile pile = new Pile();
        assert pile.drop(low).isEmpty();
        assert pile.drop(new Card("C", 2)).isXeri();
        assert pile.getTopCard() == null;
        pile.drop(new Card("H", 11));
        assert pile.drop(new Card("S", 11)).isXeriWithJacks();
        pile.drop(low);
        pile.drop(high);
        assert pile.drop(new Card("C", 2)).isEmpty();
        assert pile.drop(new Card("D", 11)).getCards().size() == 4;
        System.out.println("Checks passed.");
    }
}
