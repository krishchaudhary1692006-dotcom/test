import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Student Grade Calculator ===");
        System.out.print("Enter student's name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter marks for Math (out of 100): ");
        int math = scanner.nextInt();
        
        System.out.print("Enter marks for Science (out of 100): ");
        int science = scanner.nextInt();
        
        System.out.print("Enter marks for English (out of 100): ");
        int english = scanner.nextInt();
        
        // Calculate total and average
        int totalMarks = math + science + english;
        double averagePercentage = (double) totalMarks / 3;
        
        // Determine Grade
        String grade;
        if (averagePercentage >= 90) {
            grade = "A (Excellent)";
        } else if (averagePercentage >= 80) {
            grade = "B (Very Good)";
        } else if (averagePercentage >= 70) {
            grade = "C (Good)";
        } else if (averagePercentage >= 60) {
            grade = "D (Average)";
        } else {
            grade = "F (Fail)";
        }
        
        // Display Results
        System.out.println("\n--- Student Result ---");
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + totalMarks + " / 300");
        System.out.println("Average Percentage: " + String.format("%.2f", averagePercentage) + "%");
        System.out.println("Grade: " + grade);
        
        scanner.close();
    }
}
