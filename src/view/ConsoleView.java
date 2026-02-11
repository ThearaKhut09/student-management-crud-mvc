package view;

import dto.StudentRequest;
import dto.StudentResponse;
import exception.StudentNotFoundException;
import exception.ValidationException;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private final Scanner scanner;

    public ConsoleView() {
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║     STUDENT MANAGEMENT SYSTEM (CRUD)      ║");
        System.out.println("╚═══════════════════════════════════════════╝");
        System.out.println("  1. View All Students");
        System.out.println("  2. View Student by ID");
        System.out.println("  3. Add New Student");
        System.out.println("  4. Update Student");
        System.out.println("  5. Delete Student");
        System.out.println("  6. Search Students by Name");
        System.out.println("  0. Exit");
        System.out.println("───────────────────────────────────────────");
        System.out.print("  Choose option: ");
    }

    public int getMenuChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            return choice;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void displayStudents(List<StudentResponse> students) {
        if (students.isEmpty()) {
            System.out.println("\n⚠ No students found!");
            return;
        }

        System.out.println("\n╔═══════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                    STUDENT LIST                                               ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════════════════════════════════════╝");
        System.out.println(String.format("%-5s %-22s %-28s %-18s %-8s", "ID", "NAME", "EMAIL", "MAJOR", "GPA"));
        System.out.println("─────────────────────────────────────────────────────────────────────────────────────────────────");

        for (StudentResponse student : students) {
            System.out.println(String.format("%-5d %-22s %-28s %-18s %.2f",
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getMajor(),
                student.getGpa()
            ));
        }
        System.out.println("─────────────────────────────────────────────────────────────────────────────────────────────────");
        System.out.println("Total students: " + students.size());
    }

    public void displayStudent(StudentResponse student) {
        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║          STUDENT DETAILS                  ║");
        System.out.println("╚═══════════════════════════════════════════╝");
        System.out.println("  ID    : " + student.getId());
        System.out.println("  Name  : " + student.getName());
        System.out.println("  Email : " + student.getEmail());
        System.out.println("  Major : " + student.getMajor());
        System.out.println("  GPA   : " + student.getGpa());
        System.out.println("───────────────────────────────────────────");
    }

    public int getStudentId() {
        System.out.print("\nEnter Student ID: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public StudentRequest getStudentInput() {
        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║        ENTER STUDENT INFORMATION          ║");
        System.out.println("╚═══════════════════════════════════════════╝");

        System.out.print("  Name  : ");
        String name = scanner.nextLine();

        System.out.print("  Email : ");
        String email = scanner.nextLine();

        System.out.print("  Major : ");
        String major = scanner.nextLine();

        System.out.print("  GPA   : ");
        double gpa;
        try {
            gpa = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            gpa = -1;
        }

        return new StudentRequest(name, email, major, gpa);
    }

    public String getSearchQuery() {
        System.out.print("\nEnter name to search: ");
        return scanner.nextLine();
    }

    public void displaySuccess(String message) {
        System.out.println("\n✓ SUCCESS: " + message);
    }

    public void displayError(String message) {
        System.out.println("\n✗ ERROR: " + message);
    }

    public void displayException(Exception e) {
        if (e instanceof StudentNotFoundException) {
            displayError(e.getMessage());
        } else if (e instanceof ValidationException) {
            displayError(e.getMessage());
        } else {
            displayError("An unexpected error occurred: " + e.getMessage());
        }
    }

    public void displayInvalidChoice() {
        displayError("Invalid choice! Please try again.");
    }

    public void displayExitMessage() {
        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║   Thank you for using the system!         ║");
        System.out.println("║   Goodbye! 👋                             ║");
        System.out.println("╚═══════════════════════════════════════════╝");
    }

    public void pause() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }

    public void clearScreen() {
        // Print multiple new lines to simulate screen clear
        for (int i = 0; i < 2; i++) {
            System.out.println();
        }
    }
}

