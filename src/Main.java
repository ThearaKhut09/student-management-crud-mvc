import controller.StudentController;
import dto.StudentRequest;
import dto.StudentResponse;
import view.ConsoleView;

import java.util.List;

public class Main {
    private static final StudentController controller = new StudentController();
    private static final ConsoleView view = new ConsoleView();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            view.clearScreen();
            view.displayMenu();
            int choice = view.getMenuChoice();

            try {
                switch (choice) {
                    case 1:
                        handleViewAll();
                        break;
                    case 2:
                        handleViewById();
                        break;
                    case 3:
                        handleCreate();
                        break;
                    case 4:
                        handleUpdate();
                        break;
                    case 5:
                        handleDelete();
                        break;
                    case 6:
                        handleSearch();
                        break;
                    case 0:
                        running = false;
                        view.displayExitMessage();
                        break;
                    default:
                        view.displayInvalidChoice();
                }

                if (running && choice != 0) {
                    view.pause();
                }
            } catch (Exception e) {
                view.displayException(e);
                view.pause();
            }
        }
    }

    private static void handleViewAll() {
        List<StudentResponse> students = controller.getAllStudents();
        view.displayStudents(students);
    }

    private static void handleViewById() {
        int id = view.getStudentId();
        if (id <= 0) {
            view.displayError("Invalid ID!");
            return;
        }

        StudentResponse student = controller.getStudentById(id);
        view.displayStudent(student);
    }

    private static void handleCreate() {
        StudentRequest request = view.getStudentInput();
        StudentResponse response = controller.createStudent(request);
        view.displaySuccess("Student created successfully with ID: " + response.getId());
        view.displayStudent(response);
    }

    private static void handleUpdate() {
        int id = view.getStudentId();
        if (id <= 0) {
            view.displayError("Invalid ID!");
            return;
        }

        // Show current data
        StudentResponse current = controller.getStudentById(id);
        System.out.println("\nCurrent Data:");
        view.displayStudent(current);

        System.out.println("\nEnter new data:");
        StudentRequest request = view.getStudentInput();
        StudentResponse response = controller.updateStudent(id, request);
        view.displaySuccess("Student updated successfully!");
        view.displayStudent(response);
    }

    private static void handleDelete() {
        int id = view.getStudentId();
        if (id <= 0) {
            view.displayError("Invalid ID!");
            return;
        }

        // Show student before deletion
        StudentResponse student = controller.getStudentById(id);
        view.displayStudent(student);

        System.out.print("\nAre you sure you want to delete this student? (yes/no): ");
        String confirm = new java.util.Scanner(System.in).nextLine();

        if (confirm.equalsIgnoreCase("yes") || confirm.equalsIgnoreCase("y")) {
            controller.deleteStudent(id);
            view.displaySuccess("Student deleted successfully!");
        } else {
            view.displaySuccess("Deletion cancelled.");
        }
    }

    private static void handleSearch() {
        String query = view.getSearchQuery();
        List<StudentResponse> results = controller.searchStudents(query);

        if (results.isEmpty()) {
            view.displayError("No students found matching: " + query);
        } else {
            System.out.println("\nSearch results for: " + query);
            view.displayStudents(results);
        }
    }
}

