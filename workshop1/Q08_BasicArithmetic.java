package workshop1;
import java.util.Scanner;

public class Q08_BasicArithmetic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first integer: ");
        int first = input.nextInt();

        System.out.print("Enter second integer: ");
        int second = input.nextInt();

        System.out.println("Addition: " + (first + second));
        System.out.println("Subtraction: " + (first - second));
        System.out.println("Multiplication: " + (first * second));

        if (second == 0) {
            System.out.println("Division: Cannot divide by zero.");
        } else {
            double division = (double) first / second;
            System.out.println("Division: " + division);
        }

        input.close();
    }
}
