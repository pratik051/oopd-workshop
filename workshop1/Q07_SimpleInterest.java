package workshop1;
import java.util.Scanner;

public class Q07_SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double principal = input.nextDouble();

        System.out.print("Enter annual rate of interest (%): ");
        double rate = input.nextDouble();

        System.out.print("Enter time period in years: ");
        double time = input.nextDouble();

        double interest = (principal * rate * time) / 100.0;
        System.out.println("Simple interest: " + interest);

        input.close();
    }
}
