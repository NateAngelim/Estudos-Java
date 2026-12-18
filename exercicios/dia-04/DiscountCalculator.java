import java.util.Scanner;

public class DiscountCalculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double precoUnitario;
        int quantidade;
        double descontoPercentual = 0.0;
        double subtotal;
        double total;

        System.out.print("Enter the price of the product: $ ");
        precoUnitario = scanner.nextDouble();

        System.out.print("Enter the quantity of the product: ");
        quantidade = scanner.nextInt();

        subtotal = precoUnitario * quantidade;

        if (quantidade >= 3) {
            descontoPercentual = 0.10;
            System.out.println("Congratulations! You have a 10% discount!");
        }

        total = subtotal - (subtotal * descontoPercentual);

        System.out.printf("Your subtotal is: $ %.2f%n", subtotal);
        System.out.printf("The total bill is: $ %.2f%n", total);

        scanner.close();
    }
}
