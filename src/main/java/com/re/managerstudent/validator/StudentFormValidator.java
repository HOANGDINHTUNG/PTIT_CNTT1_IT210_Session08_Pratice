package com.re.managerstudent.validator;

import com.re.managerstudent.dto.StudentForm;
import com.re.managerstudent.service.StudentService;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import java.util.Set;

@Component
public class StudentFormValidator implements Validator {

    private static final Set<String> VALID_MAJORS = Set.of("CNTT", "Kinh tế", "Ngoại ngữ");

    private final StudentService studentService;

    public StudentFormValidator(StudentService studentService) {
        this.studentService = studentService;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return StudentForm.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        StudentForm form = (StudentForm) target;

        if (form.getMajor() != null && !form.getMajor().isBlank()) {
            if (!VALID_MAJORS.contains(form.getMajor())) {
                errors.rejectValue("major", "major.invalid", "Ngành học không hợp lệ");
            }
        }

        if (form.getStudentCode() != null && !form.getStudentCode().isBlank()) {
            if (studentService.isStudentCodeDuplicated(form.getStudentCode(), form.getId())) {
                errors.rejectValue("studentCode", "studentCode.duplicated", "Mã sinh viên đã tồn tại");
            }
        }

        if (form.getEmail() != null && !form.getEmail().isBlank()) {
            if (studentService.isEmailDuplicated(form.getEmail(), form.getId())) {
                errors.rejectValue("email", "email.duplicated", "Email đã tồn tại");
            }
        }
    }
}