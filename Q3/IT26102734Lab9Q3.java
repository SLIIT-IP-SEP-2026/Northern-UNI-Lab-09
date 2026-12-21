public class IT26102734Lab9Q3 {

    public static int add(int x, int y) {
        return x + y;
    }

    public static int multiply(int x, int y) {
        return x * y;
    }

    public static int square(int x) {
        return x * x;
    }

    public static void main(String[] args) {
        int result1 = square(add(multiply(3, 4), multiply(5, 7)));
        int result2 = add(square(3), add(square(4), square(multiply(3, 5))));

        System.out.println("Result 1: " + result1);
        System.out.println("Result 2: " + result2);
    }
}
