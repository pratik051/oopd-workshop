
package workshop4;

class MyCheckedException extends Exception {
    MyCheckedException(String message) {
        super(message);
    }
}

public class Q17_CustomCheckedException {

    static void checkNumber(int number)
            throws MyCheckedException {

        if (number < 0) {
            throw new MyCheckedException(
                "Number cannot be negative."
            );
        }

        System.out.println("Valid number: " + number);
    }

    public static void main(String[] args) {

        try {
            checkNumber(-5);
        } catch (MyCheckedException e) {
            System.out.println(e.getMessage());
        }
    }
}
