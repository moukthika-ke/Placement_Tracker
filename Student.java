import java.util.Scanner;

/** Stores one student's placement-related academic details. */
public class Student {
    private int rollNumber;
    private String studentName;
    private double cgpa;
    private int aptitudeScore;

    public Student() {
        // Supports entering the details later with inputData().
    }

    public Student(int rollNumber, String studentName, double cgpa, int aptitudeScore) {
        setRollNumber(rollNumber);
        setStudentName(studentName);
        setCgpa(cgpa);
        setAptitudeScore(aptitudeScore);
    }

    /** Reads this student's data from the supplied scanner. */
    public void inputData(Scanner scanner) {
        if (scanner == null) {
            throw new IllegalArgumentException("Scanner cannot be null.");
        }
        System.out.print("Roll number: ");
        setRollNumber(Integer.parseInt(scanner.nextLine().trim()));
        System.out.print("Student name: ");
        setStudentName(scanner.nextLine());
        System.out.print("CGPA (0-10): ");
        setCgpa(Double.parseDouble(scanner.nextLine().trim()));
        System.out.print("Aptitude score: ");
        setAptitudeScore(Integer.parseInt(scanner.nextLine().trim()));
    }

    public void displayData() {
        System.out.printf("%-10d %-22s %-8.2f %-14d %-10s%n",
                rollNumber, studentName, cgpa, aptitudeScore,
                checkEligibility() ? "Eligible" : "Not eligible");
    }

    /** Eligibility follows the brief's stated CGPA threshold. */
    public boolean checkEligibility() {
        return cgpa >= 7.5;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        if (rollNumber <= 0) {
            throw new IllegalArgumentException("Roll number must be positive.");
        }
        this.rollNumber = rollNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        if (studentName == null || studentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be blank.");
        }
        this.studentName = studentName.trim();
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        if (Double.isNaN(cgpa) || cgpa < 0.0 || cgpa > 10.0) {
            throw new IllegalArgumentException("CGPA must be between 0 and 10.");
        }
        this.cgpa = cgpa;
    }

    public int getAptitudeScore() {
        return aptitudeScore;
    }

    public void setAptitudeScore(int aptitudeScore) {
        if (aptitudeScore < 0) {
            throw new IllegalArgumentException("Aptitude score cannot be negative.");
        }
        this.aptitudeScore = aptitudeScore;
    }
}
