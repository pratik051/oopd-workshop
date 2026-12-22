
package workshop4;

public class Q14_MultiCatch {
    public static void main(String[] args) {

        try {
            int a = Integer.parseInt("abc");
            System.out.println(a);

        } catch (NumberFormatException | NullPointerException e) {
            System.out.println("Exception handled: " + e);
        }

        System.out.println("Program continues.");
    }
}
