package workshop1;
public class Q12_Rectangle {
    private double width;
    private double height;

    public Q12_Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public String toString() {
        return "Rectangle{width=" + width + ", height=" + height + "}";
    }

    public static void main(String[] args) {
        Q12_Rectangle rectangle = new Q12_Rectangle(5.5, 3.0);
        System.out.println(rectangle);
    }
}
