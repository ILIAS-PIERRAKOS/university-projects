public class Card{
    private String suit;
    private int rank;

    public Card(String suit, int rank){
        this.suit = suit;
        this.rank = rank;
    }

    public String toString() {
        String rankString;
        switch(rank) {
            case 11:
                rankString = "J";
                break;
            case 12:
                rankString = "Q";
                break;
            case 13:
                rankString = "K";
                break;
            case 14:
                rankString = "A";
                break;
            default:
                rankString = String.valueOf(rank);
        }
        return rankString + suit;
    }

    // Both games compare ranks independently of suit.
    @Override
    public boolean equals(Object obj) {
        return obj instanceof Card && rank == ((Card) obj).rank;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(rank);
    }

    public boolean consecutive(Card other) {
        return Math.abs(rank - other.rank) == 1;
    }

    public boolean greaterThan(Card other) {
        return rank > other.rank;
    }

    public boolean between(Card[] cards) {
        return rank > cards[0].rank && rank < cards[1].rank;
    }

    public boolean isJack() { return rank == 11; }
    public boolean isHighCard() { return rank >= 10; }
    public boolean isTwoClubs() { return rank == 2 && suit.equals("C"); }
    public boolean isTenDiamond() { return rank == 10 && suit.equals("D"); }

    public int getPoints() {
        if (isTenDiamond()) return 2;
        return isHighCard() || isTwoClubs() ? 1 : 0;
    }
}
