package workshop1;
import java.util.Scanner;

public class Q04_TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter side a: ");
        double a = input.nextDouble();

        System.out.print("Enter side b: ");
        double b = input.nextDouble();

        System.out.print("Enter side c: ");
        double c = input.nextDouble();

        if (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("These sides cannot form a triangle.");
        } else {
            double s = (a + b + c) / 2.0;
            double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
            System.out.println("Area of the triangle: " + area);
        }

        input.close();
    }
}
