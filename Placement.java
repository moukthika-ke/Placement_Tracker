

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Operations over a group of students. */
public class Placement {
    private final List<Student> students;

    public Placement(List<Student> students) {
        if (students == null) {
            throw new IllegalArgumentException("Student list cannot be null.");
        }
        this.students = new ArrayList<Student>(students);
        if (this.students.contains(null)) {
            throw new IllegalArgumentException("Student list cannot contain null.");
        }
    }

    public Student linearSearch(int rollNumber) {
        for (Student student : students) {
            if (student.getRollNumber() == rollNumber) {
                return student;
            }
        }
        return null;
    }

    /** Sorts the stored records in ascending roll-number order. */
    public void sortByRollNumber() {
        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student first, Student second) {
                return Integer.compare(first.getRollNumber(), second.getRollNumber());
            }
        });
    }

    /** Call sortByRollNumber() before using this search. */
    public Student binarySearch(int rollNumber) {
        int low = 0;
        int high = students.size() - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            int currentRollNumber = students.get(middle).getRollNumber();
            if (currentRollNumber == rollNumber) {
                return students.get(middle);
            }
            if (currentRollNumber < rollNumber) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return null;
    }

    public int countEligible() {
        return countEligible(0);
    }

    private int countEligible(int index) {
        if (index >= students.size()) {
            return 0;
        }
        int current = students.get(index).checkEligibility() ? 1 : 0;
        return current + countEligible(index + 1);
    }

    public double calculateAverageCGPA() {
        if (students.isEmpty()) {
            throw new IllegalStateException("Cannot calculate an average for no students.");
        }
        return calculateCgpaSum(0) / students.size();
    }

    private double calculateCgpaSum(int index) {
        if (index >= students.size()) {
            return 0.0;
        }
        return students.get(index).getCgpa() + calculateCgpaSum(index + 1);
    }

    public Student findHighestCGPA() {
        if (students.isEmpty()) {
            throw new IllegalStateException("Cannot find a highest CGPA with no students.");
        }
        return findHighestCGPA(0);
    }

    private Student findHighestCGPA(int index) {
        if (index == students.size() - 1) {
            return students.get(index);
        }
        Student highestInRest = findHighestCGPA(index + 1);
        Student current = students.get(index);
        return current.getCgpa() >= highestInRest.getCgpa() ? current : highestInRest;
    }
    public boolean isEmpty() {
        return students.isEmpty();
    }

    public void saveToFile(String fileName) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (Student s : students) {
                writer.println(s.getRollNumber() + "," + s.getStudentName() + ","
                        + s.getCgpa() + "," + s.getAptitudeScore());
            }
        }
    }

    public void loadFromFile(String fileName) throws IOException {
        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }
        List<Student> loaded = new ArrayList<Student>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length != 4) {
                    ErrorLogger.logError("Skipped a bad line in " + fileName + ": " + line, null);
                    continue;
                }
                try {
                    loaded.add(new Student(Integer.parseInt(parts[0].trim()), parts[1],
                            Double.parseDouble(parts[2].trim()), Integer.parseInt(parts[3].trim())));
                } catch (IllegalArgumentException e) {
                    ErrorLogger.logError("Skipped an invalid record in " + fileName + ": " + line, e);
                }
            }
        }
        students.clear();
        students.addAll(loaded);
    }

    public void displayAllStudents() {
        System.out.printf("%-10s %-22s %-8s %-14s %-10s%n",
                "Roll No.", "Name", "CGPA", "Aptitude", "Status");
        for (Student student : students) {
            student.displayData();
        }
    }
    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        students.add(student);
    }
}
