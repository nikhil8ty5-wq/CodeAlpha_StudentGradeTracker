import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private int rollNo;
    private double marks;

    public Student(String name, int rollNo, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public double getMarks() {
        return marks;
    }

    public String getGrade() {
        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 50) return "D";
        return "F";
    }
}

public class StudentGradeTracker {

    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Show Summary");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    displaySummary();
                    break;

                case 4:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void addStudent() {

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter roll number: ");
        int rollNo = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter marks (0-100): ");
        double marks = Double.parseDouble(scanner.nextLine());

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100.");
            return;
        }

        students.add(new Student(name, rollNo, marks));

        System.out.println("Student added successfully!");
    }

    private static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }

        System.out.println("\n----- STUDENT REPORT -----");

        System.out.printf("%-20s %-10s %-10s %-10s%n",
                "Name", "Roll No", "Marks", "Grade");

        for (Student student : students) {

            System.out.printf("%-20s %-10d %-10.2f %-10s%n",
                    student.getName(),
                    student.getRollNo(),
                    student.getMarks(),
                    student.getGrade());
        }
    }

    private static void displaySummary() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        double total = 0;
        double highest = students.get(0).getMarks();
        double lowest = students.get(0).getMarks();

        String highestStudent = students.get(0).getName();
        String lowestStudent = students.get(0).getName();

        for (Student student : students) {

            double marks = student.getMarks();

            total += marks;

            if (marks > highest) {
                highest = marks;
                highestStudent = student.getName();
            }

            if (marks < lowest) {
                lowest = marks;
                lowestStudent = student.getName();
            }
        }

        double average = total / students.size();

        System.out.println("\n===== SUMMARY =====");
        System.out.println("Total Students : " + students.size());
        System.out.printf("Average Marks  : %.2f%n", average);
        System.out.printf("Highest Marks  : %.2f (%s)%n",
                highest, highestStudent);
        System.out.printf("Lowest Marks   : %.2f (%s)%n",
                lowest, lowestStudent);
    }
}