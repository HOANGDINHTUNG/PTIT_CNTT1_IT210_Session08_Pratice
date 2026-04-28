package com.re.managerstudent.repository;
import com.re.managerstudent.model.Student;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class StudentRepository {

    private final Map<Long, Student> students = new LinkedHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public StudentRepository() {
        save(new Student(null, "SV1001", "Nguyễn Văn An", "an@gmail.com", "CNTT", 8.2));
        save(new Student(null, "SV1002", "Trần Thị Bình", "binh@gmail.com", "Kinh tế", 7.5));
        save(new Student(null, "SV1003", "Lê Minh Cường", "cuong@gmail.com", "Ngoại ngữ", 9.0));
        save(new Student(null, "SV1004", "Phạm Gia Huy", "huy@gmail.com", "CNTT", 6.8));
        save(new Student(null, "SV1005", "Đỗ Thảo My", "my@gmail.com", "Kinh tế", 8.6));
        save(new Student(null, "SV1006", "Hoàng Quốc Việt", "viet@gmail.com", "CNTT", 7.9));
    }

    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(students.get(id));
    }

    public Student save(Student student) {
        if (student.getId() == null) {
            student.setId(idGenerator.incrementAndGet());
        }

        students.put(student.getId(), student);
        return student;
    }

    public void deleteById(Long id) {
        students.remove(id);
    }

    public boolean existsByStudentCode(String studentCode) {
        return students.values()
                .stream()
                .anyMatch(s -> s.getStudentCode().equalsIgnoreCase(studentCode));
    }

    public boolean existsByEmail(String email) {
        return students.values()
                .stream()
                .anyMatch(s -> s.getEmail().equalsIgnoreCase(email));
    }

    public boolean existsByStudentCodeAndIdNot(String studentCode, Long id) {
        return students.values()
                .stream()
                .anyMatch(s -> s.getStudentCode().equalsIgnoreCase(studentCode)
                        && !Objects.equals(s.getId(), id));
    }

    public boolean existsByEmailAndIdNot(String email, Long id) {
        return students.values()
                .stream()
                .anyMatch(s -> s.getEmail().equalsIgnoreCase(email)
                        && !Objects.equals(s.getId(), id));
    }
}