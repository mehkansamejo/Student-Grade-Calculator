import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = input.nextLine();

        System.out.print("Enter Total Marks: ");
        double total = input.nextDouble();

        System.out.print("Enter Obtained Marks: ");
        double obtained = input.nextDouble();

        double percentage = (obtained / total) * 100;

        String grade;

        if (percentage >= 80)
            grade = "A+";
        else if (percentage >= 70)
            grade = "A";
        else if (percentage >= 60)
            grade = "B";
        else if (percentage >= 50)
            grade = "C";
        else
            grade = "Fail";

        System.out.println("\n----- RESULT -----");
        System.out.println("Student: " + name);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);

        input.close();
    }
}