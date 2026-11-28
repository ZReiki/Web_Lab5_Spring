package ua.edu.nuos.web_lab5_spring.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

// результат запиту для сторінки «Запити»: назва, текст JPQL, тип рядків і самі рядки
@Getter
@AllArgsConstructor
public class QueryResult {
    private String title;
    private String jpql;
    private String type; // students, groups, stats або teachers — визначає, яку таблицю показати
    private List<?> rows;
}
