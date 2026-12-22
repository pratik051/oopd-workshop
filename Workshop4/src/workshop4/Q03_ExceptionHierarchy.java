
package workshop4;

public class Q03_ExceptionHierarchy {
    public static void main(String[] args) {

        /*
         * Object
         *   |
         * Throwable
         *   |
         *   |---- Error
         *   |      |---- OutOfMemoryError
         *   |      |---- StackOverflowError
         *   |
         *   |---- Exception
         *          |---- IOException
         *          |---- SQLException
         *          |
         *          |---- RuntimeException
         *                 |---- ArithmeticException
         *                 |---- NullPointerException
         *                 |---- ArrayIndexOutOfBoundsException
         */

        try {
            int number = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException handled.");
        }

        System.out.println("Hierarchy demonstrated.");
    }
}
