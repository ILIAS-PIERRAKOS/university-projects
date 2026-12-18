import java.util.Scanner;

public class DominoesGame{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to dominoes!");
        System.out.println("\nGive your player name: ");
        String name = scanner.nextLine();

        Player human = new Player(name);
        Player computer = new Player("Computer");

        String answer;

        do {
            DominoesRound round = new DominoesRound(human, computer);
            round.playRound(scanner);

            System.out.print("Do you want to play another round? (y/n): ");
            answer = scanner.next().trim().toLowerCase();

        } while (answer.equals("y"));

        System.out.println("\nFinal score:");
        System.out.println(human + ": " + human.getPoints() + " points");
        System.out.println(computer + ": " + computer.getPoints() + " points");

        if (human.getPoints() > computer.getPoints()) {
            System.out.println("win " + human + "!");
        } else if (human.getPoints() < computer.getPoints()) {
            System.out.println("Computer win!");
        } else {
            System.out.println("Draw!");
        }

        System.out.println("Thank you for playing!");
    }
}
