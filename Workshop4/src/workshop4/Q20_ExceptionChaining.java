
package workshop4;

public class Q20_ExceptionChaining {
    public static void main(String[] args) {

        try {
            try {
                int result = 10 / 0;
            } catch (ArithmeticException e) {

                throw new Exception(
                    "Calculation failed.", e
                );
            }

        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}
