
package workshop4;

import java.util.Scanner;

class NegativeNumberException extends Exception {
    NegativeNumberException(String message) {
        super(message);
    }
}

public class Q06_NegativeNumberException {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            int number = sc.nextInt();

            if (number < 0) {
                throw new NegativeNumberException(
                    "Negative numbers are not allowed."
                );
            }

            System.out.println("Number: " + number);

        } catch (NegativeNumberException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Please enter a valid integer.");
        }

        sc.close();
    }
}
