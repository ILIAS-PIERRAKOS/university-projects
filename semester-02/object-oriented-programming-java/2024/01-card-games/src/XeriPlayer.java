import java.util.ArrayList;
import java.util.Scanner;

public class XeriPlayer {
    private String playerName;
    private Hand hand;
    private ArrayList<Card> collectedCards;
    private int xeriCount;
    private int points;

    // Constructor
    public XeriPlayer(String playerName) {
        this.playerName = playerName;
        this.hand = new Hand();
        this.collectedCards = new ArrayList<>();
        this.xeriCount = 0;
        this.points = 0;
    }

    // Method to distribute 6 cards to the player
    public void getCards(CardStack deck) {
        for (int i = 0; i < 6; i++) {
            hand.addCard(deck.draw());
        }
    }

    // Method to select a card from the player's hand
    private Scanner input;

    public Card selectCard() {
        if (input == null) input = new Scanner(System.in);
        return selectCard(input);
    }

    public Card selectCard(Scanner scanner) {
        System.out.println("Your hand:");
        hand.print();
        System.out.print("Enter the position of the card you want to play: ");
        Card card;
        do {
            card = hand.getCard(scanner.nextInt());
        } while (card == null);
        return card;
    }

    // Method for the computer player to select a card
    public Card selectComputerCard(Card topCard) {
        System.out.println(playerName + "'s hand:");
        hand.print();
        return hand.selectComputerCard(topCard);
    }

    // Method to collect cards from the table
    public void collectCards(CollectedCards collected) {
        if (!collected.isEmpty()) {
            collectedCards.addAll(collected.getCards());
            if (collected.isXeri()) {
                xeriCount++;
                if (collected.isXeriWithJacks()) {
                    xeriCount++;
                }
            }
        }
    }

    // Method to compute the points of the player's hand
    public void computePoints() {
        int collectedPoints = 0;
        for (Card card : collectedCards) {
            collectedPoints += card.getPoints();
        }
        points = collectedPoints + 10 * xeriCount;
    }

    public int getPoints() {
        return points;
    }

    // Method to compare the card count with another player
    public void compareCardCount(XeriPlayer otherPlayer) {
        if (collectedCards.size() > otherPlayer.collectedCards.size()) {
            points += 3;
        } else if (collectedCards.size() < otherPlayer.collectedCards.size()) {
            otherPlayer.points += 3;
        }
    }

    // Optional method to check if the hand is empty
    public boolean outOfCards() {
        return hand.isEmpty();
    }
}
