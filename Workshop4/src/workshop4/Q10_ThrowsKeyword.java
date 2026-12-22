
package workshop4;

import java.io.FileReader;
import java.io.IOException;

public class Q10_ThrowsKeyword {

    static void readFile() throws IOException {
        FileReader file = new FileReader("test.txt");
        file.close();
        System.out.println("File read successfully.");
    }

    public static void main(String[] args) {

        try {
            readFile();
        } catch (IOException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
    }
}
