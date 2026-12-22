
package workshop4;

public class Q11_FinallyBlock {
    public static void main(String[] args) {

        try {
            int result = 10 / 2;
            System.out.println("Result: " + result);

        } catch (Exception e) {
            System.out.println("Exception occurred.");

        } finally {
            System.out.println("Finally block always executes.");
        }
    }
}
