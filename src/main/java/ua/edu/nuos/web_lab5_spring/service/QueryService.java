package ua.edu.nuos.web_lab5_spring.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ua.edu.nuos.web_lab5_spring.model.QueryResult;
import ua.edu.nuos.web_lab5_spring.repository.GroupRepository;
import ua.edu.nuos.web_lab5_spring.repository.StudentRepository;
import ua.edu.nuos.web_lab5_spring.repository.TeacherRepository;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class QueryService {
    // назви запитів для випадного списку на сторінці
    public static final Map<Integer, String> TITLES = new LinkedHashMap<>();

    static {
        TITLES.put(1, "1. Студенти вибраної групи");
        TITLES.put(2, "2. Групи, які курує викладач");
        TITLES.put(3, "3. Статистика по групах (кількість студентів, староста)");
        TITLES.put(4, "4. Пошук студентів за частиною прізвища");
        TITLES.put(5, "5. Викладачі, які не курують жодної групи");
        TITLES.put(6, "6. Групи вибраного року вступу");
    }

    private final TeacherService teacherService;
    private final GroupService groupService;
    private final StudentService studentService;

    // виконує вибраний запит і повертає результат разом із текстом JPQL
    public QueryResult run(int q, Long groupId, Long teacherId, String lastNamePart, Integer year) {
        String title = TITLES.get(q);
        return switch (q) {
            case 1 -> new QueryResult(title, StudentRepository.BY_GROUP, "students",
                    studentService.findByGroup(required(groupId, "Група")));
            case 2 -> new QueryResult(title, GroupRepository.BY_CURATOR, "groups",
                    groupService.findByCurator(required(teacherId, "Викладач")));
            case 3 -> new QueryResult(title, GroupRepository.STATISTICS, "stats",
                    groupService.getStatistics());
            case 4 -> {
                if (lastNamePart == null || lastNamePart.isBlank()) {
                    throw new IllegalArgumentException("Поле «Частина прізвища» обов'язкове!");
                }
                yield new QueryResult(title, StudentRepository.SEARCH_BY_LAST_NAME, "students",
                        studentService.searchByLastName(lastNamePart));
            }
            case 5 -> new QueryResult(title, TeacherRepository.WITHOUT_GROUPS, "teachers",
                    teacherService.findWithoutGroups());
            case 6 -> new QueryResult(title, GroupRepository.STATISTICS_BY_YEAR, "stats",
                    groupService.getStatisticsByYear(required(year, "Рік вступу")));
            default -> throw new IllegalArgumentException("Невідомий запит!");
        };
    }

    private static <T> T required(T value, String fieldName) {
        if (value == null) {
            throw new IllegalArgumentException("Поле «" + fieldName + "» обов'язкове!");
        }
        return value;
    }
}
