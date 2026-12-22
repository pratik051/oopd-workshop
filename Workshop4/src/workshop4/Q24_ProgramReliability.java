
package workshop4;

public class Q24_ProgramReliability {
    public static void main(String[] args) {

        int a = 20;
        int b = 0;

        System.out.println("Program started.");

        try {
            int result = a / b;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }

        System.out.println("Program continues safely.");
        System.out.println("Program completed.");
    }
}
