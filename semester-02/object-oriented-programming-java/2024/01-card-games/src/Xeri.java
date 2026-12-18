public class Xeri {
    public static void main(String[] args) {
        // Create players
        XeriPlayer userPlayer = new XeriPlayer("User");
        XeriPlayer computerPlayer = new XeriPlayer("Computer");

        // Create deck and pile
        CardStack deck = new CardStack();
        deck.shuffle();
        Pile pile = new Pile();
        pile.fill(deck);

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        while (!deck.isEmpty()) {
            userPlayer.getCards(deck);
            computerPlayer.getCards(deck);
            while (!userPlayer.outOfCards()) {
                pile.printTopCard();
                userPlayer.collectCards(pile.drop(userPlayer.selectCard(scanner)));
                pile.printTopCard();
                Card reply = computerPlayer.selectComputerCard(pile.getTopCard());
                System.out.println("Computer played " + reply);
                computerPlayer.collectCards(pile.drop(reply));
            }
        }

        userPlayer.computePoints();
        computerPlayer.computePoints();
        userPlayer.compareCardCount(computerPlayer);

        // Print final points
        System.out.println("User points: " + userPlayer.getPoints());
        System.out.println("Computer points: " + computerPlayer.getPoints());

        // Determine winner
        if (userPlayer.getPoints() > computerPlayer.getPoints()) {
            System.out.println("User wins!");
        } else if (userPlayer.getPoints() < computerPlayer.getPoints()) {
            System.out.println("Computer wins!");
        } else {
            System.out.println("It's a tie!");
        }
    }
}
