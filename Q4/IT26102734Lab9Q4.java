import java.util.Scanner;

public class IT26102734Lab9Q4 {

    public static double calcFinalMark(double assignment, double exam) {
        return assignment * 30 / 100 + exam * 70 / 100;
    }

    public static char findGrades(double finalMark) {
        if (finalMark >= 75) {
            return 'A';
        } else if (finalMark >= 60) {
            return 'B';
        } else if (finalMark >= 45) {
            return 'C';
        } else {
            return 'F';
        }
    }

    public static void printDetails(String name, double assignment, double exam, double finalMark, char grade) {
        System.out.println(name + "\t" + assignment + "\t" + exam + "\t" + finalMark + "\t" + grade);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter student name: ");
            String name = input.next();
            System.out.print("Enter assignment mark: ");
            double assignment = input.nextDouble();
            System.out.print("Enter exam mark: ");
            double exam = input.nextDouble();

            double finalMark = calcFinalMark(assignment, exam);
            char grade = findGrades(finalMark);
            printDetails(name, assignment, exam, finalMark, grade);
        }
    }
}
