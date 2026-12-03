package ua.chnu.enrollment.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ua.chnu.enrollment.model.Student;
import ua.chnu.enrollment.repository.StudentRepository;
import ua.chnu.enrollment.repository.SubjectRepository;

import java.util.HashSet;
import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;

    public StudentController(StudentRepository studentRepository, SubjectRepository subjectRepository) {
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", studentRepository.findAllByOrderByLastNameAscFirstNameAsc());
        return "students/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        return showForm(new Student(), model);
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Student student = studentRepository.findById(id).orElseThrow();
        return showForm(student, model);
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("student") Student student, BindingResult result,
                       @RequestParam(required = false) List<Long> subjectIds, Model model) {
        student.setSubjects(subjectIds == null ? new HashSet<>() : new HashSet<>(subjectRepository.findAllById(subjectIds)));
        if (result.hasErrors()) {
            return showForm(student, model);
        }
        studentRepository.save(student);
        return "redirect:/students";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        studentRepository.deleteById(id);
        return "redirect:/students";
    }

    private String showForm(Student student, Model model) {
        model.addAttribute("student", student);
        model.addAttribute("allSubjects", subjectRepository.findAllByOrderByNameAsc());
        return "students/form";
    }
}
