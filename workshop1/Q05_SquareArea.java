package workshop1;
import java.util.Scanner;

public class Q05_SquareArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the length of one side: ");
        double side = input.nextDouble();

        double area = side * side;
        System.out.println("Area of the square: " + area);

        input.close();
    }
}
