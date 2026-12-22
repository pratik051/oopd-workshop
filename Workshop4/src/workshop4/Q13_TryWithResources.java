
package workshop4;

import java.io.FileReader;
import java.io.IOException;

public class Q13_TryWithResources {
    public static void main(String[] args) {

        try (FileReader reader = new FileReader("test.txt")) {

            int data;

            while ((data = reader.read()) != -1) {
                System.out.print((char) data);
            }

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }

        System.out.println("\nFile closed automatically.");
    }
}
