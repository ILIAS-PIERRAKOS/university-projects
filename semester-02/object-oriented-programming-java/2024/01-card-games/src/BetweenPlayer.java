import java.util.Scanner;

public class BetweenPlayer {
    private final Scanner scanner;
    private int money;

    public BetweenPlayer(int initialMoney) {
        this(initialMoney, new Scanner(System.in));
    }

    public BetweenPlayer(int initialMoney, Scanner scanner) {
        this.scanner = scanner;
        this.money = initialMoney;
    }

    // This method it is for player bid
    public int bid(int pot) {
        System.out.println("Pot: " + pot + ", Your Money: " + money);
        System.out.print("Enter your bid: ");

        int bidAmount = Math.max(1, scanner.nextInt());

        bidAmount = Math.min(bidAmount, money);
        bidAmount = Math.min(bidAmount, pot);
        return bidAmount;
    }

    // Add money to player
    public void addMoney(int amount) {
        this.money += amount;
    }

    // Subtract money from the player
    public void subtractMoney(int amount) {
        this.money -= amount;
    }

    // Check if player is out of money
    public boolean isBroke() {
        return money <= 0;
    }
}
