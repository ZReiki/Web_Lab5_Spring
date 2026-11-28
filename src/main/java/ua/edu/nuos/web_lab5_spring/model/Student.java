package ua.edu.nuos.web_lab5_spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id", nullable = false, unique = true)
    private Long studentId;

    // група студента (зв'язок N:1 з таблицею academic_groups)
    @ManyToOne
    @JoinColumn(name = "group_id")
    private AcademicGroup group;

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

    @Size(max = 32, message = "Не більше 32 символів")
    @Column(name = "student_card_no")
    private String studentCardNo;

    @Column(name = "is_headman")
    private boolean headman;

    public String getFullName() {
        return lastName + " " + firstName + (middleName == null || middleName.isBlank() ? "" : " " + middleName);
    }
}
