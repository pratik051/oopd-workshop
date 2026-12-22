
package workshop4;

public class Q25_ThrowVsThrows {

    // throws declares an exception
    static void checkAge(int age) throws Exception {

        if (age < 18) {
            // throw manually throws an exception
            throw new Exception("You must be 18 or above.");
        }

        System.out.println("You are eligible.");
    }

    public static void main(String[] args) {

        try {
            checkAge(16);

        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
