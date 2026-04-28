package com.re.managerstudent.dto;

import jakarta.validation.constraints.*;

public class StudentForm {
    private Long id;

    @NotBlank(message = "Mã sinh viên không được để trống")
    @Pattern(regexp = "^SV\\d{4}$", message = "Mã sinh viên phải có định dạng SV + 4 chứu số, VD : SV0001")
    private String studentCode;

    @NotBlank(message = "Họ và tn không được để trống")
    @Size(min = 5, max = 100, message = "Họ tên phải từ 5 dến 100 kí tự")
    private String fullName;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email phải đúng định dạng")
    private String email;

    @NotBlank(message = "Ngaành hoọc không được để trống")
    private String major;

    @NotNull(message = "GPA không được để trống")
    @DecimalMin(value = "0.0",message = "GPA phải từ 0.0 tở lên")
    @DecimalMax(value = "10.0", message = "GPA không vượt quá 10.0")
    private Double gpa;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public Double getGpa() {
        return gpa;
    }

    public void setGpa(Double gpa) {
        this.gpa = gpa;
    }
}
