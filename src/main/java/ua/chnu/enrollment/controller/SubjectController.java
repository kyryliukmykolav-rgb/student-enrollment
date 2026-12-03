package ua.chnu.enrollment.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ua.chnu.enrollment.model.Student;
import ua.chnu.enrollment.model.Subject;
import ua.chnu.enrollment.repository.SubjectRepository;
import ua.chnu.enrollment.repository.TeacherRepository;

@Controller
@RequestMapping("/subjects")
public class SubjectController {

    private final SubjectRepository subjectRepository;
    private final TeacherRepository teacherRepository;

    public SubjectController(SubjectRepository subjectRepository, TeacherRepository teacherRepository) {
        this.subjectRepository = subjectRepository;
        this.teacherRepository = teacherRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("subjects", subjectRepository.findAllByOrderByNameAsc());
        return "subjects/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        return showForm(new Subject(), model);
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        return showForm(subjectRepository.findById(id).orElseThrow(), model);
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("subject") Subject subject, BindingResult result,
                       @RequestParam(required = false) Long teacherId, Model model) {
        subject.setTeacher(teacherId == null ? null : teacherRepository.findById(teacherId).orElse(null));
        if (result.hasErrors()) {
            return showForm(subject, model);
        }
        subjectRepository.save(subject);
        return "redirect:/subjects";
    }

    @PostMapping("/{id}/delete")
    @Transactional
    public String delete(@PathVariable Long id) {
        Subject subject = subjectRepository.findById(id).orElseThrow();
        for (Student student : subject.getStudents()) {
            student.getSubjects().remove(subject);
        }
        subjectRepository.delete(subject);
        return "redirect:/subjects";
    }

    private String showForm(Subject subject, Model model) {
        model.addAttribute("subject", subject);
        model.addAttribute("teachers", teacherRepository.findAllByOrderByLastNameAscFirstNameAsc());
        return "subjects/form";
    }
}
