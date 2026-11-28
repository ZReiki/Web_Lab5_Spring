package ua.edu.nuos.web_lab5_spring.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ua.edu.nuos.web_lab5_spring.model.Teacher;
import ua.edu.nuos.web_lab5_spring.service.TeacherService;

import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@RequestMapping("/teachers")
public class TeacherController {
    private final TeacherService teacherService;

    // Retrieve: список викладачів або пошук за ID
    @GetMapping("")
    public String init(@RequestParam(required = false) Long findId, Model model) {
        if (findId != null) {
            Optional<Teacher> teacher = teacherService.findById(findId);
            model.addAttribute("teachers", teacher.map(List::of).orElse(List.of()));
            if (teacher.isEmpty()) {
                model.addAttribute("errorMessage", "Викладача з ID " + findId + " не знайдено!");
            }
        } else {
            model.addAttribute("teachers", teacherService.findAll());
        }
        model.addAttribute("findId", findId);
        model.addAttribute("teacherForm", new Teacher());
        return "teachers";
    }

    // форма редагування: та сама сторінка, але форма заповнена даними викладача
    @GetMapping("/edit/{teacherId}")
    public String editTeacher(@PathVariable("teacherId") Long id, Model model, RedirectAttributes redirect) {
        Optional<Teacher> teacher = teacherService.findById(id);
        if (teacher.isEmpty()) {
            redirect.addFlashAttribute("errorMessage", "Викладача з ID " + id + " не знайдено!");
            return "redirect:/teachers";
        }
        model.addAttribute("teachers", teacherService.findAll());
        model.addAttribute("teacherForm", teacher.get());
        return "teachers";
    }

    // Create і Update
    @PostMapping("/save")
    public String saveTeacher(@Valid @ModelAttribute("teacherForm") Teacher teacher, BindingResult result,
                              Model model, RedirectAttributes redirect) {
        if (!result.hasFieldErrors("email") && teacherService.isEmailTaken(teacher)) {
            result.rejectValue("email", "taken", "Викладач з таким email уже існує");
        }
        if (result.hasErrors()) {
            // повертаємо ту саму сторінку, щоб показати помилки під полями форми
            model.addAttribute("teachers", teacherService.findAll());
            return "teachers";
        }

        boolean isNew = teacher.getTeacherId() == null;
        try {
            Teacher saved = teacherService.save(teacher);
            redirect.addFlashAttribute("successMessage", isNew
                    ? "Викладача " + saved.getFullName() + " успішно додано!"
                    : "Дані викладача успішно оновлено!");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        } catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("errorMessage", "Дані порушують обмеження бази даних!");
        }
        return "redirect:/teachers";
    }

    // Delete
    @PostMapping("/delete/{teacherId}")
    public String deleteTeacher(@PathVariable("teacherId") Long id, RedirectAttributes redirect) {
        try {
            Teacher deleted = teacherService.delete(id);
            redirect.addFlashAttribute("successMessage", "Викладача " + deleted.getFullName() + " успішно видалено!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        } catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("errorMessage", "Запис не можна видалити, бо на нього посилаються інші записи!");
        }
        return "redirect:/teachers";
    }
}
