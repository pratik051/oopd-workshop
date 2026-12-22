
package workshop4;

public class Q04_MultipleExceptions {
    public static void main(String[] args) {

        int choice = 3;

        try {
            if (choice == 1) {
                int a = 10 / 0;
            } else if (choice == 2) {
                int arr[] = {1, 2, 3};
                System.out.println(arr[5]);
            } else {
                String str = null;
                System.out.println(str.length());
            }

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception occurred.");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is invalid.");

        } catch (NullPointerException e) {
            System.out.println("Null value encountered.");
        }
    }
}
