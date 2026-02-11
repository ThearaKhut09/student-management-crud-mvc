package db;

import model.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Database {
    private static Database instance;
    private List<Student> students;
    private int currentId;

    private Database() {
        students = new ArrayList<>();
        currentId = 1;
        // Add some initial data
        seedData();
    }

    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    private void seedData() {
        students.add(new Student(currentId++, "John Doe", "john.doe@email.com", "Computer Science", 3.8));
        students.add(new Student(currentId++, "Jane Smith", "jane.smith@email.com", "Mathematics", 3.9));
        students.add(new Student(currentId++, "Bob Johnson", "bob.johnson@email.com", "Physics", 3.5));
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Optional<Student> getStudentById(int id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst();
    }

    public Student addStudent(Student student) {
        student.setId(currentId++);
        students.add(student);
        return student;
    }

    public boolean updateStudent(int id, Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                updatedStudent.setId(id);
                students.set(i, updatedStudent);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(int id) {
        return students.removeIf(s -> s.getId() == id);
    }

    public List<Student> searchStudentsByName(String name) {
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }
}

