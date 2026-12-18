import java.util.Random;
import java.util.Scanner;

public class RandomDraw {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int number;
        int luckyNumber;

        System.out.print("Enter your number(1-99): ");
        number = scanner.nextInt();

        if (number <= 0 || number >= 100) {
            System.out.println("Invalid number.");

        } else {
            luckyNumber = random.nextInt(1, 100);
            System.out.println("The number of the winner is: " + luckyNumber);

            if (number == luckyNumber) {
                System.out.println("Congratulations! You win the prize.");
            }

            else {
                System.out.println("Unfortunately, you didn't win, better luck next time.");
            }
        }
        scanner.close();

    }
}
