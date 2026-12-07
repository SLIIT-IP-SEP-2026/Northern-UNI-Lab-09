public class IT26102674Lab9Q3 {
    public static int add(int a, int b) {
        return a + b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int square(int a) {
        return a * a;
    }

    public static void main(String[] args) {
        // i. (3 * 4 + 5 * 7)^2
        int part1_a = multiply(3, 4);
        int part1_b = multiply(5, 7);
        int sum1 = add(part1_a, part1_b);
        int result1 = square(sum1);

        // ii. (4 + 7)^2 + (8 + 3)^2
        int sum2_a = add(4, 7);
        int sq2_a = square(sum2_a);
        int sum2_b = add(8, 3);
        int sq2_b = square(sum2_b);
        int result2 = add(sq2_a, sq2_b);

        System.out.println("Result of (3 * 4 + 5 * 7)²   : " + result1);
        System.out.println("Result of (4 + 7)² + (8 + 3)² : " + result2);
    }
}
