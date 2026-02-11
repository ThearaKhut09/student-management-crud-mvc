package mapper;

import dto.StudentRequest;
import dto.StudentResponse;
import model.Student;

public class StudentMapper {

    public static Student toEntity(StudentRequest request, int id) {
        return new Student(
            id,
            request.getName(),
            request.getEmail(),
            request.getMajor(),
            request.getGpa()
        );
    }

    public static Student toEntity(StudentRequest request) {
        return new Student(
            0, // ID will be generated
            request.getName(),
            request.getEmail(),
            request.getMajor(),
            request.getGpa()
        );
    }

    public static StudentResponse toResponse(Student student) {
        return StudentResponse.fromStudent(student);
    }
}

