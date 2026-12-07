import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final String DATA_FILE = "students.txt";

    public static void main(String[] args) {
        ErrorLogger.initialize();
        Scanner scanner = new Scanner(System.in);
        Placement placement = new Placement(new ArrayList<Student>());

        try {
            if (new File(DATA_FILE).exists()) {
                placement.loadFromFile(DATA_FILE);
            } else {
                placement.addStudent(new Student(105, "Aarav", 8.1, 78));
                placement.addStudent(new Student(101, "Diya", 7.4, 83));
                placement.addStudent(new Student(104, "Ishaan", 9.2, 91));
                placement.addStudent(new Student(102, "Meera", 7.8, 75));
                placement.addStudent(new Student(103, "Kabir", 6.9, 88));
                placement.saveToFile(DATA_FILE);
            }
        } catch (Exception e) {
            ErrorLogger.logError("Could not load student data.", e);
            System.out.println("Could not load saved data: " + e.getMessage());
        }

        int choice;
        do {
            choice = -1;
            printMenu();
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
                handleChoice(choice, placement, scanner);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (Exception e) {
                ErrorLogger.logError("Menu operation failed.", e);
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 0);

        try {
            placement.saveToFile(DATA_FILE);
        } catch (IOException e) {
            ErrorLogger.logError("Could not save student data.", e);
        }
        scanner.close();
        System.out.println("Data saved. Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n===== PLACEMENT ELIGIBILITY TRACKER =====");
        System.out.println("1. Add a student");
        System.out.println("2. Display all students");
        System.out.println("3. Linear search by roll number");
        System.out.println("4. Binary search by roll number");
        System.out.println("5. Sort by roll number");
        System.out.println("6. Count eligible students (CGPA >= 7.5)");
        System.out.println("7. Average CGPA");
        System.out.println("8. Student with highest CGPA");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }
    private static void handleChoice(int choice, Placement placement, Scanner scanner)
            throws IOException {
        switch (choice) {
            case 1:
                Student s = new Student();
                s.inputData(scanner);
                if (placement.linearSearch(s.getRollNumber()) != null) {
                    System.out.println("That roll number already exists.");
                } else {
                    placement.addStudent(s);
                    placement.saveToFile(DATA_FILE);
                    System.out.println("Student added and saved.");
                }
                break;
            case 2:
                placement.displayAllStudents();
                break;
            case 3:
                showResult(placement.linearSearch(readRoll(scanner)));
                break;
            case 4:
                placement.sortByRollNumber(); // binary search needs sorted data
                showResult(placement.binarySearch(readRoll(scanner)));
                break;
            case 5:
                placement.sortByRollNumber();
                placement.displayAllStudents();
                break;
            case 6:
                System.out.println("Eligible students: " + placement.countEligible());
                break;
            case 7:
                System.out.printf("Average CGPA: %.2f%n", placement.calculateAverageCGPA());
                break;
            case 8:
                showResult(placement.findHighestCGPA());
                break;
            case 0:
                break;
            default:
                System.out.println("Invalid choice. Pick a number from 0 to 8.");
        }
    }

    private static int readRoll(Scanner scanner) {
        System.out.print("Enter roll number: ");
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private static void showResult(Student student) {
        if (student == null) {
            System.out.println("No matching student was found.");
        } else {
            student.displayData();
        }
    }
}