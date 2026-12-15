import java.util.Scanner;

public class Main{

    public static void main(String[] args){

        //circumference = 2 * Math.PI * radius;

        Scanner scanner = new Scanner(System.in);

        double radius;
        double circumference;

        System.out.print("Enter the radius of the circle: ");
        radius = scanner.nextDouble();

        circumference = 2 * Math.PI * radius;

        System.out.println("The circumferece is: " + circumference);

        scanner.close();

    }

}
