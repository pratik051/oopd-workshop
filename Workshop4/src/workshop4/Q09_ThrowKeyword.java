
package workshop4;

public class Q09_ThrowKeyword {
    public static void main(String[] args) {

        int age = 15;

        try {
            if (age < 18) {
                throw new IllegalArgumentException(
                    "Invalid age. You must be 18 or above."
                );
            }

            System.out.println("You are eligible.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
