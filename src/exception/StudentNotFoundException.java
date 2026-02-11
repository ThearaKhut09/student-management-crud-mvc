package exception;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(String message) {
        super(message);
    }

    public StudentNotFoundException(int id) {
        super("Student with ID " + id + " not found!");
    }
}

