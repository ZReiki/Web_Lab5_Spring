package ua.edu.nuos.web_lab5_spring.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ua.edu.nuos.web_lab5_spring.service.GroupService;
import ua.edu.nuos.web_lab5_spring.service.StudentService;
import ua.edu.nuos.web_lab5_spring.service.TeacherService;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final TeacherService teacherService;
    private final GroupService groupService;
    private final StudentService studentService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("teachersCount", teacherService.count());
        model.addAttribute("groupsCount", groupService.count());
        model.addAttribute("studentsCount", studentService.count());
        return "index";
    }
}
