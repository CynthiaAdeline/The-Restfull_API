package com.assignment.question2_student_api.repository.student;

import com.assignment.question2_student_api.model.student.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByMajorIgnoreCase(String major);
    List<Student> findByGpaGreaterThanEqual(Double gpa);
    boolean existsByEmail(String email);
}