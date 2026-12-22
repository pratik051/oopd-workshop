
package workshop4;

import java.io.FileReader;
import java.io.IOException;

public class Q05_CheckedUnchecked {
    public static void main(String[] args) {

        // Checked Exception
        try {
            FileReader file = new FileReader("test.txt");
            file.close();
            System.out.println("File opened.");
        } catch (IOException e) {
            System.out.println("Checked Exception: " + e);
        }

        // Unchecked Exception
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: " + e);
        }
    }
}
