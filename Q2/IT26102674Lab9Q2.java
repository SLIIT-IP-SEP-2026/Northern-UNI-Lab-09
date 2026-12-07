import java.util.Scanner;

public class IT26102674Lab9Q2 {
    public static double circleArea(double radius) {
        return Math.PI * Math.pow(radius, 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the radius of the circle: ");
        double radius = scanner.nextDouble();

        double area = circleArea(radius);
        System.out.printf("Area of the circle: %.2f%n", area);

        scanner.close();
    }
}
