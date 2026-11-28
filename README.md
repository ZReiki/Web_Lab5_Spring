# Web_Lab5_Spring

Лабораторна робота №5 з дисципліни «Web-технології та Web-дизайн».
Вебзастосунок на Spring Boot (Spring MVC + Thymeleaf + Spring Data JPA) для роботи з БД MySQL `thesis_flow_lab4`
(та сама база, що й у лабораторній №4).

## Архітектура

`Controller` → `Service` (бізнес-логіка, перевірки) → `Repository` (Spring Data JPA) → MySQL; результат показують шаблони Thymeleaf.

| Таблиця | Сутність | Зв'язки |
|---|---|---|
| `teachers` | `Teacher` | `@OneToMany groups` |
| `academic_groups` | `AcademicGroup` | `@ManyToOne curator`, `@OneToMany students` |
| `students` | `Student` | `@ManyToOne group` |

## Можливості

- CRUD для трьох таблиць: додавання, перегляд, пошук за ID, редагування, видалення.
- Валідація форм (Bean Validation) з повідомленнями під полями; перевірка унікальності email, шифру групи, номера квитка.
- Заборона видалення куратора групи та групи зі студентами (перевірка в сервісі).
- Підтвердження або скасування додавання, редагування й видалення в модальному вікні (JavaScript + Bootstrap).
- Сторінка «Запити»: 6 JPQL-запитів із параметрами, результат у таблиці та текст запиту.

## Запуск

1. Якщо БД ще не створена, виконати `sql/schema.sql` і `sql/data.sql`.
2. Скопіювати `src/main/resources/application.properties.example` у `application.properties` і вказати пароль.
3. Запустити `WebLab5SpringApplication` в IntelliJ IDEA і відкрити `http://localhost:8080/`.
