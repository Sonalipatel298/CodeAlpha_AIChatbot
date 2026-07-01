import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentGrades = new ArrayList<>();

        System.out.println("=============================================");
        System.out.println("    Welcome to CodeAlpha Grade Tracker       ");
        System.out.println("=============================================");
        
        System.out.print("Enter total number of students: ");
        int totalStudents = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        for (int i = 1; i <= totalStudents; i++) {
            System.out.print("\nEnter name for student " + i + ": ");
            String name = scanner.nextLine();
            studentNames.add(name);

            System.out.print("Enter grade for " + name + " (0-100): ");
            int grade = scanner.nextInt();
            scanner.nextLine(); // Clear buffer
            studentGrades.add(grade);
        }

        if (studentGrades.isEmpty()) {
            System.out.println("No data entered.");
            scanner.close();
            return;
        }

        int totalSum = 0;
        int highestGrade = studentGrades.get(0);
        int lowestGrade = studentGrades.get(0);
        
        String highestStudent = studentNames.get(0);
        String lowestStudent = studentNames.get(0);

        for (int i = 0; i < studentGrades.size(); i++) {
            int currentGrade = studentGrades.get(i);
            totalSum += currentGrade;

            if (currentGrade > highestGrade) {
                highestGrade = currentGrade;
                highestStudent = studentNames.get(i);
            }

            if (currentGrade < lowestGrade) {
                lowestGrade = currentGrade;
                lowestStudent = studentNames.get(i);
            }
        }

        double average = (double) totalSum / totalStudents;

        System.out.println("\n=============================================");
        System.out.println("        STUDENT GRADE REPORT (SUMMARY)       ");
        System.out.println("=============================================");
        System.out.println("Total Students: " + totalStudents);
        System.out.printf("Class Average: %.2f%%\n", average);
        System.out.println("Highest Score: " + highestGrade + " (" + highestStudent + ")");
        System.out.println("Lowest Score: " + lowestGrade + " (" + lowestStudent + ")");
        System.out.println("=============================================");
        
        scanner.close();
    }
}