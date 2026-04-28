package com.re.managerstudent.controller;

import com.re.managerstudent.dto.StudentForm;
import com.re.managerstudent.model.Student;
import com.re.managerstudent.service.StudentService;
import com.re.managerstudent.validator.StudentFormValidator;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/student")
public class StudentController {

    private static final int PAPE_SIZE = 5;

    private final StudentService studentService;

    private final StudentFormValidator studentFormValidator;

    public StudentController(StudentService studentService, StudentFormValidator studentFormValidator){
        this.studentFormValidator = studentFormValidator;
        this.studentService = studentService;
    }

    @GetMapping
    public String list(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            Model model
    ){
        int totalItem = studentService.countStudents(keyword);
        int totalPages = (int) Math.ceil((double) totalItem / PAPE_SIZE);

        if(page < 0){
            page = 0;
        }

        if(page > 0 && page >= totalPages){
            page = totalPages - 1;
        }

        List<Student> students = studentService.findStudents(keyword, sortBy, sortBy, page, PAPE_SIZE);

        model.addAttribute("students", students);
        model.addAttribute("keyword", keyword);
        model.addAttribute("page", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseSortDir", "asc".equalsIgnoreCase(sortDir) ? "desc" : "asc");

        return "students/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model){
        model.addAttribute("studentForm", new StudentForm());
        model.addAttribute("majors", List.of("CNTT", "Kinh tế", "Ngoại ngữ"));
        model.addAttribute("formTitle", "Thêm sinh viên");
        model.addAttribute("actionUrl", "/students/create");

        return "students/form";
    }

    @PostMapping("/create")
    public String create(
            @Valid @ModelAttribute("studentForm") StudentForm studentForm,
            BindingResult bindingResult,
            Model model
    ){
        studentFormValidator.validate(studentForm, bindingResult);

        if (bindingResult.hasErrors()) {
            model.addAttribute("majors", List.of("CNTT", "Kinh tế", "Ngoại ngữ"));
            model.addAttribute("formTitle", "Thêm sinh viên");
            model.addAttribute("actionUrl", "/students/create");

            return "students/form";
        }

        studentService.create(studentForm);

        return "redirect:/students?page=0";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(
            @PathVariable Long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            Model model
    ) {
        Student student = studentService.findStudentById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sinh viên"));

        StudentForm form = new StudentForm();

        form.setId(student.getId());
        form.setStudentCode(student.getStudentCode());
        form.setFullName(student.getFullName());
        form.setEmail(student.getEmail());
        form.setMajor(student.getMajor());
        form.setGpa(student.getGpa());

        model.addAttribute("studentForm", form);
        model.addAttribute("majors", List.of("CNTT", "Kinh tế", "Ngoại ngữ"));
        model.addAttribute("formTitle", "Cập nhật sinh viên");
        model.addAttribute("actionUrl", "/students/" + id + "/edit");

        model.addAttribute("page", page);
        model.addAttribute("keyword", keyword);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);

        return "students/form";
    }

    @PostMapping("/{id}/edit")
    public String update(
            @PathVariable Long id,
            @Valid @ModelAttribute("studentForm") StudentForm studentForm,
            BindingResult bindingResult,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            Model model
    ) {
        studentForm.setId(id);

        studentFormValidator.validate(studentForm, bindingResult);

        if (bindingResult.hasErrors()) {
            model.addAttribute("majors", List.of("CNTT", "Kinh tế", "Ngoại ngữ"));
            model.addAttribute("formTitle", "Cập nhật sinh viên");
            model.addAttribute("actionUrl", "/students/" + id + "/edit");

            model.addAttribute("page", page);
            model.addAttribute("keyword", keyword);
            model.addAttribute("sortBy", sortBy);
            model.addAttribute("sortDir", sortDir);

            return "students/form";
        }

        studentService.update(id, studentForm);

        return "redirect:/students?page=" + page
                + "&keyword=" + keyword
                + "&sortBy=" + sortBy
                + "&sortDir=" + sortDir;
    }

    @PostMapping("/{id}/delete")
    public String delete(
            @PathVariable Long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {
        studentService.delete(id);

        return "redirect:/students?page=" + page
                + "&keyword=" + keyword
                + "&sortBy=" + sortBy
                + "&sortDir=" + sortDir;
    }

    @GetMapping("/")
    public String redirectToList() {
        return "redirect:/students";
    }

}
