package ua.edu.nuos.web_lab5_spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "teachers")
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "teacher_id", nullable = false, unique = true)
    private Long teacherId;

    @NotBlank(message = "Вкажіть прізвище")
    @Size(max = 100, message = "Не більше 100 символів")
    @Column(name = "last_name")
    private String lastName;

    @NotBlank(message = "Вкажіть ім'я")
    @Size(max = 100, message = "Не більше 100 символів")
    @Column(name = "first_name")
    private String firstName;

    @Size(max = 100, message = "Не більше 100 символів")
    @Column(name = "middle_name")
    private String middleName;

    @NotBlank(message = "Вкажіть email")
    @Email(message = "Некоректний email")
    @Size(max = 150, message = "Не більше 150 символів")
    @Column(name = "email")
    private String email;

    @Size(max = 100, message = "Не більше 100 символів")
    @Column(name = "academic_title")
    private String academicTitle;

    @Size(max = 100, message = "Не більше 100 символів")
    @Column(name = "degree")
    private String degree;

    // групи, які курує викладач (зворотна сторона зв'язку 1:N)
    @OneToMany(mappedBy = "curator")
    private List<AcademicGroup> groups = new ArrayList<>();

    // повне ПІБ для таблиць і випадних списків
    public String getFullName() {
        return lastName + " " + firstName + (middleName == null || middleName.isBlank() ? "" : " " + middleName);
    }
}
