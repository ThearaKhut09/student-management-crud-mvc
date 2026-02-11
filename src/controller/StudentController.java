package controller;

import dto.StudentRequest;
import dto.StudentResponse;
import exception.StudentNotFoundException;
import exception.ValidationException;
import mapper.StudentMapper;
import model.Student;
import db.Database;

import java.util.List;
import java.util.stream.Collectors;

public class StudentController {
    private final Database database;

    public StudentController() {
        this.database = Database.getInstance();
    }

    public List<StudentResponse> getAllStudents() {
        return database.getAllStudents().stream()
                .map(StudentMapper::toResponse)
                .collect(Collectors.toList());
    }

    public StudentResponse getStudentById(int id) {
        Student student = database.getStudentById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        return StudentMapper.toResponse(student);
    }

    public StudentResponse createStudent(StudentRequest request) {
        validateStudentRequest(request);
        Student student = StudentMapper.toEntity(request);
        Student savedStudent = database.addStudent(student);
        return StudentMapper.toResponse(savedStudent);
    }

    public StudentResponse updateStudent(int id, StudentRequest request) {
        validateStudentRequest(request);

        // Check if student exists
        database.getStudentById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        Student student = StudentMapper.toEntity(request, id);
        database.updateStudent(id, student);
        return StudentMapper.toResponse(student);
    }

    public void deleteStudent(int id) {
        boolean deleted = database.deleteStudent(id);
        if (!deleted) {
            throw new StudentNotFoundException(id);
        }
    }

    public List<StudentResponse> searchStudents(String name) {
        return database.searchStudentsByName(name).stream()
                .map(StudentMapper::toResponse)
                .collect(Collectors.toList());
    }

    private void validateStudentRequest(StudentRequest request) {
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new ValidationException("Name cannot be empty!");
        }
        if (request.getEmail() == null || !request.getEmail().contains("@")) {
            throw new ValidationException("Invalid email format!");
        }
        if (request.getMajor() == null || request.getMajor().trim().isEmpty()) {
            throw new ValidationException("Major cannot be empty!");
        }
        if (request.getGpa() < 0.0 || request.getGpa() > 4.0) {
            throw new ValidationException("GPA must be between 0.0 and 4.0!");
        }
    }
}

