import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Student Grade Tracker
 * A console-based Java application to add students, manage their grades,
 * and display class performance statistics.
 */
public class StudentGradeTracker {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Student> students = new ArrayList<>();

    private static class Student {
        private final String name;
        private final List<Double> grades;

        Student(String name) {
            this.name = name;
            this.grades = new ArrayList<>();
        }

        void addGrade(double grade) {
            grades.add(grade);
        }

        String getName() {
            return name;
        }

        List<Double> getGrades() {
            return grades;
        }

        double getAverage() {
            if (grades.isEmpty()) return 0.0;
            double total = 0.0;
            for (double grade : grades) total += grade;
            return total / grades.size();
        }

        double getHighest() {
            double highest = Double.NEGATIVE_INFINITY;
            for (double grade : grades) highest = Math.max(highest, grade);
            return grades.isEmpty() ? 0.0 : highest;
        }

        double getLowest() {
            double lowest = Double.POSITIVE_INFINITY;
            for (double grade : grades) lowest = Math.min(lowest, grade);
            return grades.isEmpty() ? 0.0 : lowest;
        }
    }

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("================================");
        System.out.println("       STUDENT GRADE TRACKER");
        System.out.println("================================");

        while (running) {
            displayMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addGradeToStudent();
                case 3 -> displayStudentDetails();
                case 4 -> displaySummaryReport();
                case 5 -> running = false;
                default -> System.out.println("Invalid option. Please choose 1-5.");
            }
        }

        System.out.println("Thank you for using Student Grade Tracker!");
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\\n----------- MAIN MENU -----------");
        System.out.println("1. Add student");
        System.out.println("2. Add grade to a student");
        System.out.println("3. View student details");
        System.out.println("4. Display class summary report");
        System.out.println("5. Exit");
    }

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Student name cannot be empty.");
            return;
        }

        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                System.out.println("A student with that name already exists.");
                return;
            }
        }

        students.add(new Student(name));
        System.out.println("Student added successfully.");
    }

    private static void addGradeToStudent() {
        Student student = selectStudent();
        if (student == null) return;

        double grade = readDouble("Enter grade (0-100): ");
        if (grade < 0 || grade > 100) {
            System.out.println("Grade must be between 0 and 100.");
            return;
        }

        student.addGrade(grade);
        System.out.println("Grade added successfully for " + student.getName() + ".");
    }

    private static void displayStudentDetails() {
        Student student = selectStudent();
        if (student == null) return;

        System.out.println("\\n--- STUDENT DETAILS ---");
        System.out.println("Name: " + student.getName());

        if (student.getGrades().isEmpty()) {
            System.out.println("No grades have been entered yet.");
            return;
        }

        System.out.println("Grades: " + student.getGrades());
        System.out.printf("Average: %.2f%n", student.getAverage());
        System.out.printf("Highest: %.2f%n", student.getHighest());
        System.out.printf("Lowest:  %.2f%n", student.getLowest());
    }

    private static void displaySummaryReport() {
        System.out.println("\\n================ CLASS SUMMARY REPORT ================");

        if (students.isEmpty()) {
            System.out.println("No students have been added yet.");
            return;
        }

        System.out.printf("%-22s %-10s %-12s %-12s %-12s%n",
                "Student", "Grades", "Average", "Highest", "Lowest");
        System.out.println("----------------------------------------------------------------");

        double totalOfAllGrades = 0.0;
        int totalGradeCount = 0;
        double classHighest = Double.NEGATIVE_INFINITY;
        double classLowest = Double.POSITIVE_INFINITY;

        for (Student student : students) {
            List<Double> grades = student.getGrades();

            if (grades.isEmpty()) {
                System.out.printf("%-22s %-10d %-12s %-12s %-12s%n",
                        student.getName(), 0, "N/A", "N/A", "N/A");
                continue;
            }

            System.out.printf("%-22s %-10d %-12.2f %-12.2f %-12.2f%n",
                    student.getName(), grades.size(), student.getAverage(),
                    student.getHighest(), student.getLowest());

            for (double grade : grades) {
                totalOfAllGrades += grade;
                totalGradeCount++;
                classHighest = Math.max(classHighest, grade);
                classLowest = Math.min(classLowest, grade);
            }
        }

        System.out.println("----------------------------------------------------------------");
        if (totalGradeCount > 0) {
            System.out.printf("Class average: %.2f%n", totalOfAllGrades / totalGradeCount);
            System.out.printf("Highest grade: %.2f%n", classHighest);
            System.out.printf("Lowest grade:  %.2f%n", classLowest);
            System.out.println("Total students: " + students.size());
            System.out.println("Total grades entered: " + totalGradeCount);
        } else {
            System.out.println("No grades have been entered for any student yet.");
        }
    }

    private static Student selectStudent() {
        if (students.isEmpty()) {
            System.out.println("No students found. Add a student first.");
            return null;
        }

        System.out.println("\\nStudent list:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).getName());
        }

        int selection = readInt("Select student number: ");
        if (selection < 1 || selection > students.size()) {
            System.out.println("Invalid student number.");
            return null;
        }

        return students.get(selection - 1);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
