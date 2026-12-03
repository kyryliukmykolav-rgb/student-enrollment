package ua.chnu.enrollment.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ua.chnu.enrollment.model.Subject;
import ua.chnu.enrollment.model.Teacher;
import ua.chnu.enrollment.repository.TeacherRepository;

@Controller
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherRepository teacherRepository;

    public TeacherController(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("teachers", teacherRepository.findAllByOrderByLastNameAscFirstNameAsc());
        return "teachers/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("teacher", new Teacher());
        return "teachers/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("teacher", teacherRepository.findById(id).orElseThrow());
        return "teachers/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("teacher") Teacher teacher, BindingResult result) {
        if (result.hasErrors()) {
            return "teachers/form";
        }
        teacherRepository.save(teacher);
        return "redirect:/teachers";
    }

    @PostMapping("/{id}/delete")
    @Transactional
    public String delete(@PathVariable Long id) {
        Teacher teacher = teacherRepository.findById(id).orElseThrow();
        for (Subject subject : teacher.getSubjects()) {
            subject.setTeacher(null);
        }
        teacherRepository.delete(teacher);
        return "redirect:/teachers";
    }
}
