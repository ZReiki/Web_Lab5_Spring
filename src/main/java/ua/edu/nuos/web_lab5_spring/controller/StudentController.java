package ua.edu.nuos.web_lab5_spring.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ua.edu.nuos.web_lab5_spring.model.Student;
import ua.edu.nuos.web_lab5_spring.service.GroupService;
import ua.edu.nuos.web_lab5_spring.service.StudentService;

import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;
    private final GroupService groupService;

    // Retrieve: список студентів, пошук за ID або фільтр за групою
    @GetMapping("")
    public String init(@RequestParam(required = false) Long findId,
                       @RequestParam(required = false) Long groupId,
                       Model model) {
        if (findId != null) {
            Optional<Student> student = studentService.findById(findId);
            model.addAttribute("students", student.map(List::of).orElse(List.of()));
            if (student.isEmpty()) {
                model.addAttribute("errorMessage", "Студента з ID " + findId + " не знайдено!");
            }
        } else if (groupId != null) {
            model.addAttribute("students", studentService.findByGroup(groupId));
        } else {
            model.addAttribute("students", studentService.findAll());
        }
        model.addAttribute("findId", findId);
        model.addAttribute("filterGroupId", groupId);
        // вибрана у фільтрі група одразу підставляється у форму нового студента
        model.addAttribute("selectedGroupId", groupId);
        model.addAttribute("studentForm", new Student());
        model.addAttribute("groups", groupService.findAll());
        return "students";
    }

    @GetMapping("/edit/{studentId}")
    public String editStudent(@PathVariable("studentId") Long id, Model model, RedirectAttributes redirect) {
        Optional<Student> student = studentService.findById(id);
        if (student.isEmpty()) {
            redirect.addFlashAttribute("errorMessage", "Студента з ID " + id + " не знайдено!");
            return "redirect:/students";
        }
        model.addAttribute("students", studentService.findAll());
        model.addAttribute("groups", groupService.findAll());
        model.addAttribute("studentForm", student.get());
        model.addAttribute("selectedGroupId", student.get().getGroup().getGroupId());
        return "students";
    }

    // Create і Update; група приходить окремим параметром groupId
    @PostMapping("/save")
    public String saveStudent(@Valid @ModelAttribute("studentForm") Student student, BindingResult result,
                              @RequestParam(required = false) Long groupId,
                              Model model, RedirectAttributes redirect) {
        if (groupId == null) {
            result.rejectValue("group", "required", "Оберіть групу");
        }
        if (!result.hasFieldErrors("email") && studentService.isEmailTaken(student)) {
            result.rejectValue("email", "taken", "Студент з таким email уже існує");
        }
        if (!result.hasFieldErrors("studentCardNo") && studentService.isCardTaken(student)) {
            result.rejectValue("studentCardNo", "taken", "Квиток з таким номером уже існує");
        }
        if (result.hasErrors()) {
            model.addAttribute("students", studentService.findAll());
            model.addAttribute("groups", groupService.findAll());
            model.addAttribute("selectedGroupId", groupId);
            return "students";
        }

        boolean isNew = student.getStudentId() == null;
        try {
            Student saved = studentService.save(student, groupId);
            redirect.addFlashAttribute("successMessage", isNew
                    ? "Студента " + saved.getFullName() + " успішно додано!"
                    : "Дані студента успішно оновлено!");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        } catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("errorMessage", "Дані порушують обмеження бази даних!");
        }
        return "redirect:/students";
    }

    @PostMapping("/delete/{studentId}")
    public String deleteStudent(@PathVariable("studentId") Long id, RedirectAttributes redirect) {
        try {
            Student deleted = studentService.delete(id);
            redirect.addFlashAttribute("successMessage", "Студента " + deleted.getFullName() + " успішно видалено!");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/students";
    }
}
