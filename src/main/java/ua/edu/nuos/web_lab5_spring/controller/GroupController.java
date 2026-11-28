package ua.edu.nuos.web_lab5_spring.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ua.edu.nuos.web_lab5_spring.model.AcademicGroup;
import ua.edu.nuos.web_lab5_spring.service.GroupService;
import ua.edu.nuos.web_lab5_spring.service.TeacherService;

import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@RequestMapping("/groups")
public class GroupController {
    private final GroupService groupService;
    private final TeacherService teacherService;

    // Retrieve: список груп або пошук за ID
    @GetMapping("")
    public String init(@RequestParam(required = false) Long findId, Model model) {
        if (findId != null) {
            Optional<AcademicGroup> group = groupService.findById(findId);
            model.addAttribute("groups", group.map(List::of).orElse(List.of()));
            if (group.isEmpty()) {
                model.addAttribute("errorMessage", "Групу з ID " + findId + " не знайдено!");
            }
        } else {
            model.addAttribute("groups", groupService.findAll());
        }
        model.addAttribute("findId", findId);
        model.addAttribute("groupForm", new AcademicGroup());
        // список викладачів для випадного списку «Куратор»
        model.addAttribute("teachers", teacherService.findAll());
        return "groups";
    }

    @GetMapping("/edit/{groupId}")
    public String editGroup(@PathVariable("groupId") Long id, Model model, RedirectAttributes redirect) {
        Optional<AcademicGroup> group = groupService.findById(id);
        if (group.isEmpty()) {
            redirect.addFlashAttribute("errorMessage", "Групу з ID " + id + " не знайдено!");
            return "redirect:/groups";
        }
        model.addAttribute("groups", groupService.findAll());
        model.addAttribute("teachers", teacherService.findAll());
        model.addAttribute("groupForm", group.get());
        model.addAttribute("selectedCuratorId", group.get().getCurator().getTeacherId());
        return "groups";
    }

    // Create і Update; куратор приходить окремим параметром curatorId
    @PostMapping("/save")
    public String saveGroup(@Valid @ModelAttribute("groupForm") AcademicGroup group, BindingResult result,
                            @RequestParam(required = false) Long curatorId,
                            Model model, RedirectAttributes redirect) {
        if (curatorId == null) {
            result.rejectValue("curator", "required", "Оберіть куратора");
        }
        if (!result.hasFieldErrors("name") && groupService.isNameTaken(group)) {
            result.rejectValue("name", "taken", "Група з таким шифром уже існує");
        }
        if (result.hasErrors()) {
            model.addAttribute("groups", groupService.findAll());
            model.addAttribute("teachers", teacherService.findAll());
            model.addAttribute("selectedCuratorId", curatorId);
            return "groups";
        }

        boolean isNew = group.getGroupId() == null;
        try {
            AcademicGroup saved = groupService.save(group, curatorId);
            redirect.addFlashAttribute("successMessage", isNew
                    ? "Групу " + saved.getName() + " успішно додано!"
                    : "Дані групи успішно оновлено!");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        } catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("errorMessage", "Дані порушують обмеження бази даних!");
        }
        return "redirect:/groups";
    }

    @PostMapping("/delete/{groupId}")
    public String deleteGroup(@PathVariable("groupId") Long id, RedirectAttributes redirect) {
        try {
            AcademicGroup deleted = groupService.delete(id);
            redirect.addFlashAttribute("successMessage", "Групу " + deleted.getName() + " успішно видалено!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        } catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("errorMessage", "Запис не можна видалити, бо на нього посилаються інші записи!");
        }
        return "redirect:/groups";
    }
}
