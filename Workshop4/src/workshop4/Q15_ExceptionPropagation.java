
package workshop4;

public class Q15_ExceptionPropagation {

    static void method3() throws ArithmeticException {
        int result = 10 / 0;
    }

    static void method2() throws ArithmeticException {
        method3();
    }

    static void method1() throws ArithmeticException {
        method2();
    }

    public static void main(String[] args) {

        try {
            method1();
        } catch (ArithmeticException e) {
            System.out.println("Exception handled in main method.");
        }
    }
}
