import java.util.Scanner;

public class LaboratoryExercice {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalStudents;
        int passed = 0;
        int failed = 0;

        System.out.println("Select Class:");
        System.out.println("1 - ITC I21 (Computer Programming 2)");
        System.out.println("2 - ITC 122 (Info Management)");
        System.out.print("Enter choice: ");
        int classChoice = sc.nextInt();

        double passingRateRequired;

        if (classChoice == 1) {
            passingRateRequired = 0.70;
        } else if (classChoice == 2) {
            passingRateRequired = 0.40;
        } else {
            System.out.println("Invalid class selection.");
            return;
        }

        // Input number of students
        do {
            System.out.print("Enter number of students (0–99): ");
            totalStudents = sc.nextInt();
        } while (totalStudents < 0 || totalStudents > 99);

        for (int i = 1; i <= totalStudents; i++) {

            double midterm;
            double finals;

            // Midterm input validation
            while (true) {
                System.out.print("Enter Midterm grade for student " + i + ": ");
                if (sc.hasNextDouble()) {
                    midterm = sc.nextDouble();
                    break;
                } else {
                    System.out.println("Invalid input. Enter numeric value only.");
                    sc.next();
                }
            }

            // Finals input validation
            while (true) {
                System.out.print("Enter Finals grade for student " + i + ": ");
                if (sc.hasNextDouble()) {
                    finals = sc.nextDouble();
                    break;
                } else {
                    System.out.println("Invalid input. Enter numeric value only.");
                    sc.next();
                }
            }

            double finalGrade = (midterm * 0.40) + (finals * 0.60);

            if (finalGrade >= 75) {
                passed++;
            } else {
                failed++;
            }
        }

        double passedPercentage = totalStudents == 0 ? 0 : ((double) passed / totalStudents) * 100;
        double failedPercentage = totalStudents == 0 ? 0 : ((double) failed / totalStudents) * 100;

    System.out.println("\n===== RESULT SUMMARY =====");
    System.out.println("Failed students: " + failed + ", Passed students: " + passed);
    System.out.println("There are " + passed + " students passed out of " + totalStudents);
    System.out.printf("The %% value of students passed is: %.2f%%%n", passedPercentage);
    System.out.printf("The value of students failed is: %.2f%%%n", failedPercentage);
    System.out.println("The Ratio is " + passed + " : " + failed);


        // Check passing rate requirement
        if (passedPercentage >= (passingRateRequired * 100)) {
            System.out.println("Class PASSED the required passing rate.");
        } else {
            System.out.println("Class FAILED to meet the required passing rate.");
        }

        sc.close();
    }
}
