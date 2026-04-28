package com.re.managerstudent.service;

import com.re.managerstudent.dto.StudentForm;
import com.re.managerstudent.model.Student;
import com.re.managerstudent.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> findStudents(String keyword, String sortBy, String sortDir, int page, int size) {
        List<Student> filtered = studentRepository.findAll()
                .stream()
                .filter(student -> matchesKeyword(student, keyword))
                .sorted(buildComparator(sortBy, sortDir))
                .toList();

        int fromIndex = Math.max(0, page * size);

        if (fromIndex >= filtered.size()) {
            return List.of();
        }

        int toIndex = Math.min(fromIndex + size, filtered.size());

        return filtered.subList(fromIndex, toIndex);
    }

    @Override
    public int countStudents(String keyword) {
        return (int) studentRepository.findAll()
                .stream()
                .filter(student -> matchesKeyword(student, keyword))
                .count();
    }

    @Override
    public Optional<Student> findStudentById(Long id) {
        return studentRepository.findById(id);
    }

    @Override
    public void create(StudentForm form) {
        Student student = new Student();

        student.setStudentCode(form.getStudentCode());
        student.setFullName(form.getFullName());
        student.setEmail(form.getEmail());
        student.setMajor(form.getMajor());
        student.setGpa(form.getGpa());

        studentRepository.save(student);
    }

    @Override
    public void update(Long id, StudentForm form) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sinh viên"));

        student.setStudentCode(form.getStudentCode());
        student.setFullName(form.getFullName());
        student.setEmail(form.getEmail());
        student.setMajor(form.getMajor());
        student.setGpa(form.getGpa());

        studentRepository.save(student);
    }

    @Override
    public void delete(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    public boolean isStudentCodeDuplicated(String studentCode, Long currentId) {
        if (currentId == null) {
            return studentRepository.existsByStudentCode(studentCode);
        }

        return studentRepository.existsByStudentCodeAndIdNot(studentCode, currentId);
    }

    @Override
    public boolean isEmailDuplicated(String email, Long currentId) {
        if (currentId == null) {
            return studentRepository.existsByEmail(email);
        }

        return studentRepository.existsByEmailAndIdNot(email, currentId);
    }

    private boolean matchesKeyword(Student student, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return true;
        }

        String lowerKeyword = keyword.trim().toLowerCase(Locale.ROOT);

        return student.getFullName().toLowerCase(Locale.ROOT).contains(lowerKeyword)
                || student.getStudentCode().toLowerCase(Locale.ROOT).contains(lowerKeyword);
    }

    private Comparator<Student> buildComparator(String sortBy, String sortDir) {
        Comparator<Student> comparator;

        switch (sortBy) {
            case "fullName" -> comparator = Comparator.comparing(Student::getFullName, String.CASE_INSENSITIVE_ORDER);
            case "gpa" -> comparator = Comparator.comparing(Student::getGpa);
            case "studentCode" -> comparator = Comparator.comparing(Student::getStudentCode, String.CASE_INSENSITIVE_ORDER);
            default -> comparator = Comparator.comparing(Student::getId);
        }

        if ("desc".equalsIgnoreCase(sortDir)) {
            comparator = comparator.reversed();
        }

        return comparator;
    }
}