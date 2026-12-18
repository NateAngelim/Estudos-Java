import java.util.Scanner;

public class BoxMetrics {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the width of the box: ");
        double width = scanner.nextDouble();

        System.out.print("Enter the height of the box: ");
        double height = scanner.nextDouble();

        System.out.print("Enter the depth of the box: ");
        double depth = scanner.nextDouble();

        if (width <= 0 || height <= 0 || depth <= 0) {
            System.out.println("Error, please enter positive numbers!");
        } else {
            double totalSurfaceArea = 2 * (width * height + width * depth + height * depth);
            double volume = width * height * depth;
            double spaceDiagonal = Math.sqrt(
                Math.pow(width, 2) + Math.pow(height, 2) + Math.pow(depth, 2)
            );

            System.out.printf("The total surface area of the box is: %.2f%n", totalSurfaceArea);
            System.out.printf("The volume of the box is: %.2f%n", volume);
            System.out.printf("The space diagonal of the box is: %.2f%n", spaceDiagonal);
        }

        scanner.close();
    }
}
