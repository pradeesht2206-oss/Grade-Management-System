
import java.util.Scanner;

public class GradeManagementSystem {

    static final int MAX_STUDENTS = 100;
    static final int SUBJECT_COUNT = 5;

    static String[] studentNames = new String[MAX_STUDENTS];
    static double[][] studentMarks =
            new double[MAX_STUDENTS][SUBJECT_COUNT];

    static String[] subjects = {
        "Mathematics", "Science", "English",
        "History", "Computer"
    };

    static int studentCount = 0;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== GRADE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student Marks");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Averages");
            System.out.println("4. Search Student");
            System.out.println("5. Find Top Performer");
            System.out.println("6. Generate Performance Report");
            System.out.println("7. Exit");

            choice = getValidInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudentMarks();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    calculateAllAverages();
                    break;
                case 4:
                    searchStudent();
                    break;
                case 5:
                    findTopPerformer();
                    break;
                case 6:
                    generateReport();
                    break;
                case 7:
                    System.out.println("Exiting Grade Management System.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 7);

        sc.close();
    }

    static void addStudentMarks() {

        if (studentCount >= MAX_STUDENTS) {
            System.out.println("Student limit reached.");
            return;
        }

        System.out.print("Enter student name: ");
        studentNames[studentCount] = sc.nextLine();

        for (int i = 0; i < SUBJECT_COUNT; i++) {
            studentMarks[studentCount][i] =
                    getValidMark("Enter " + subjects[i] + " marks: ");
        }

        studentCount++;
        System.out.println("Student marks added successfully!");
    }

    static double getValidMark(String message) {

        double mark;

        while (true) {
            try {
                System.out.print(message);
                mark = Double.parseDouble(sc.nextLine());

                if (mark >= 0 && mark <= 100) {
                    return mark;
                }

                System.out.println("Marks must be between 0 and 100.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static int getValidInt(String message) {

        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    static double calculateAverage(int index) {

        double total = 0;

        for (int i = 0; i < SUBJECT_COUNT; i++) {
            total += studentMarks[index][i];
        }

        return total / SUBJECT_COUNT;
    }

    static double findHighest(int index) {

        double highest = studentMarks[index][0];

        for (int i = 1; i < SUBJECT_COUNT; i++) {
            if (studentMarks[index][i] > highest) {
                highest = studentMarks[index][i];
            }
        }

        return highest;
    }

    static double findLowest(int index) {

        double lowest = studentMarks[index][0];

        for (int i = 1; i < SUBJECT_COUNT; i++) {
            if (studentMarks[index][i] < lowest) {
                lowest = studentMarks[index][i];
            }
        }

        return lowest;
    }

    static String getGrade(double average) {

        if (average >= 90) return "A";
        else if (average >= 80) return "B";
        else if (average >= 70) return "C";
        else if (average >= 60) return "D";
        else return "F";
    }

    static void viewAllStudents() {

        if (studentCount == 0) {
            System.out.println("No student records available.");
            return;
        }

        for (int i = 0; i < studentCount; i++) {

            System.out.println("\nStudent: " + studentNames[i]);

            for (int j = 0; j < SUBJECT_COUNT; j++) {
                System.out.println(subjects[j] + ": "
                        + studentMarks[i][j]);
            }

            double average = calculateAverage(i);

            System.out.printf("Average: %.2f%n", average);
            System.out.println("Grade: " + getGrade(average));
        }
    }

    static void calculateAllAverages() {

        if (studentCount == 0) {
            System.out.println("No student records available.");
            return;
        }

        for (int i = 0; i < studentCount; i++) {

            double average = calculateAverage(i);

            System.out.println("\nStudent: " + studentNames[i]);
            System.out.printf("Average: %.2f%n", average);
            System.out.println("Highest Mark: " + findHighest(i));
            System.out.println("Lowest Mark: " + findLowest(i));
            System.out.println("Grade: " + getGrade(average));
        }
    }

    static void searchStudent() {

        System.out.print("Enter student name to search: ");
        String searchName = sc.nextLine();

        for (int i = 0; i < studentCount; i++) {

            if (studentNames[i].equalsIgnoreCase(searchName)) {

                double average = calculateAverage(i);

                System.out.println("Student found: " + studentNames[i]);
                System.out.printf("Average: %.2f%n", average);
                System.out.println("Grade: " + getGrade(average));
                return;
            }
        }

        System.out.println("Student not found.");
    }

    static void findTopPerformer() {

        if (studentCount == 0) {
            System.out.println("No student records available.");
            return;
        }

        int topIndex = 0;

        for (int i = 1; i < studentCount; i++) {
            if (calculateAverage(i) > calculateAverage(topIndex)) {
                topIndex = i;
            }
        }

        double average = calculateAverage(topIndex);

        System.out.println("\n===== TOP PERFORMER =====");
        System.out.println("Name: " + studentNames[topIndex]);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Grade: " + getGrade(average));
    }

    static void generateReport() {

        if (studentCount == 0) {
            System.out.println("No student records available.");
            return;
        }

        double totalClassAverage = 0;
        int gradeA = 0, gradeB = 0, gradeC = 0;
        int gradeD = 0, gradeF = 0;

        System.out.println("\n===== PERFORMANCE REPORT =====");

        System.out.println("Total Students: " + studentCount);

        System.out.println("\n--- Subject-wise Average ---");

        for (int j = 0; j < SUBJECT_COUNT; j++) {

            double subjectTotal = 0;

            for (int i = 0; i < studentCount; i++) {
                subjectTotal += studentMarks[i][j];
            }

            double subjectAverage = subjectTotal / studentCount;

            System.out.printf("%s: %.2f%n",
                    subjects[j], subjectAverage);
        }

        System.out.println("\n--- Grade Distribution ---");

        for (int i = 0; i < studentCount; i++) {

            double average = calculateAverage(i);
            totalClassAverage += average;

            String grade = getGrade(average);

            switch (grade) {
                case "A": gradeA++; break;
                case "B": gradeB++; break;
                case "C": gradeC++; break;
                case "D": gradeD++; break;
                case "F": gradeF++; break;
            }
        }

        System.out.println("Grade A: " + gradeA);
        System.out.println("Grade B: " + gradeB);
        System.out.println("Grade C: " + gradeC);
        System.out.println("Grade D: " + gradeD);
        System.out.println("Grade F: " + gradeF);

        System.out.println("\n--- Top Performer ---");

        int topIndex = 0;

        for (int i = 1; i < studentCount; i++) {
            if (calculateAverage(i) > calculateAverage(topIndex)) {
                topIndex = i;
            }
        }

        System.out.println("Name: " + studentNames[topIndex]);
        System.out.printf("Average: %.2f%n",
                calculateAverage(topIndex));
        System.out.println("Grade: "
                + getGrade(calculateAverage(topIndex)));

        System.out.println("\n--- Overall Class Summary ---");

        double overallAverage = totalClassAverage / studentCount;

        System.out.printf("Overall Class Average: %.2f%n",
                overallAverage);

        System.out.println("Report generated successfully!");
    }
}
