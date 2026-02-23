package com.assignment.question2_student_api.service.student;

import com.assignment.question2_student_api.model.student.Student;
import com.assignment.question2_student_api.repository.student.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // CREATE
    public String registerStudent(Student student) {
        if (studentRepository.existsByEmail(student.getEmail())) {
            return "Student with this email already exists";
        }
        studentRepository.save(student);
        return "Student registered successfully";
    }

    // READ - Get all
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // READ - Get by ID
    public Optional<Student> getStudentById(Long studentId) {
        return studentRepository.findById(studentId);
    }

    // READ - Get by major
    public List<Student> getStudentsByMajor(String major) {
        return studentRepository.findByMajorIgnoreCase(major);
    }

    // READ - Filter by GPA
    public List<Student> filterByGpa(Double minGpa) {
        return studentRepository.findByGpaGreaterThanEqual(minGpa);
    }

    // UPDATE
    public String updateStudent(Long studentId, Student updatedStudent) {
        if (studentRepository.existsById(studentId)) {
            updatedStudent.setStudentId(studentId);
            studentRepository.save(updatedStudent);
            return "Student updated successfully";
        }
        return "Student not found";
    }

    // DELETE
    public String deleteStudent(Long studentId) {
        if (studentRepository.existsById(studentId)) {
            studentRepository.deleteById(studentId);
            return "Student deleted successfully";
        }
        return "Student not found";
    }
}