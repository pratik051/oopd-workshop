package task07;

public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        System.out.printf("Circle area: %.2f%n", circle.area());
        System.out.printf("Rectangle area: %.2f%n", rectangle.area());
    }
}
