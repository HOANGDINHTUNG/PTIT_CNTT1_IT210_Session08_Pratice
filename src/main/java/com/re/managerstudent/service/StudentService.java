package com.re.managerstudent.service;

import com.re.managerstudent.dto.StudentForm;
import com.re.managerstudent.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {

    List<Student> findStudents(String keywork, String sortBy, String sortDir, int page, int size);

    int countStudents(String keywork);

    Optional<Student> findStudentById(Long id);

    void create(StudentForm student);

    void update(Long id, StudentForm student);

    void delete(Long id);

    boolean isStudentCodeDuplicated(String studentCode, Long currentId);

    boolean isEmailDuplicated(String email, Long currentId);
}
