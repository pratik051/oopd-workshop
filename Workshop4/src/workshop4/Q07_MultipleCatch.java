
package workshop4;

public class Q07_MultipleCatch {
    public static void main(String[] args) {

        try {
            int arr[] = {10, 20, 30};
            int result = 10 / 0;
            System.out.println(arr[5]);

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic exception caught.");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array exception caught.");

        } catch (Exception e) {
            System.out.println("General exception caught.");
        }
    }
}
