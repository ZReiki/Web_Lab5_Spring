package ua.edu.nuos.web_lab5_spring.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ua.edu.nuos.web_lab5_spring.service.GroupService;
import ua.edu.nuos.web_lab5_spring.service.QueryService;
import ua.edu.nuos.web_lab5_spring.service.TeacherService;

@Controller
@RequiredArgsConstructor
@RequestMapping("/queries")
public class QueryController {
    private final QueryService queryService;
    private final GroupService groupService;
    private final TeacherService teacherService;

    @GetMapping("")
    public String init(Model model) {
        model.addAttribute("q", 1);
        fillLists(model);
        return "queries";
    }

    @PostMapping("")
    public String run(@RequestParam int query,
                      @RequestParam(required = false) Long groupId,
                      @RequestParam(required = false) Long teacherId,
                      @RequestParam(required = false) String lastNamePart,
                      @RequestParam(required = false) Integer year,
                      Model model) {
        // зберігаємо введені параметри, щоб вони лишились у формі після виконання
        model.addAttribute("q", query);
        model.addAttribute("groupId", groupId);
        model.addAttribute("teacherId", teacherId);
        model.addAttribute("lastNamePart", lastNamePart);
        model.addAttribute("year", year);

        try {
            model.addAttribute("result", queryService.run(query, groupId, teacherId, lastNamePart, year));
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
        }
        fillLists(model);
        return "queries";
    }

    // назви запитів і списки для параметрів запитів 1 і 2
    private void fillLists(Model model) {
        model.addAttribute("queryTitles", QueryService.TITLES);
        model.addAttribute("allGroups", groupService.findAll());
        model.addAttribute("allTeachers", teacherService.findAll());
    }
}
