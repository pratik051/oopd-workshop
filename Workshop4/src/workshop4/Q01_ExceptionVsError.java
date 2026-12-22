
package workshop4;

public class Q01_ExceptionVsError {

    public static void main(String[] args) {

        // Exception demonstration
        try {
            throw new Exception("This is an Exception");
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // Error demonstration
        try {
            throw new AssertionError("This is an Error");
        } catch (Error e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        System.out.println("Program completed.");
    }
}
