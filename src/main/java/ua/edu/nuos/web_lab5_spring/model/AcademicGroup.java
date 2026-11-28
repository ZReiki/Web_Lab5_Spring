package ua.edu.nuos.web_lab5_spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "academic_groups")
public class AcademicGroup {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "group_id", nullable = false, unique = true)
    private Long groupId;

    @NotBlank(message = "Вкажіть шифр групи")
    @Size(max = 32, message = "Не більше 32 символів")
    @Column(name = "name")
    private String name;

    @NotNull(message = "Вкажіть рік вступу")
    @Min(value = 2000, message = "Рік вступу має бути не раніше 2000")
    @Max(value = 2100, message = "Рік вступу має бути не пізніше 2100")
    @Column(name = "admission_year")
    private Integer admissionYear;

    @Size(max = 100, message = "Не більше 100 символів")
    @Column(name = "specialty_code")
    private String specialtyCode;

    @Size(max = 150, message = "Не більше 150 символів")
    @Column(name = "department_name")
    private String departmentName;

    // куратор групи (зв'язок N:1 з таблицею teachers)
    @ManyToOne
    @JoinColumn(name = "curator_teacher_id")
    private Teacher curator;

    // студенти групи (зворотна сторона зв'язку 1:N)
    @OneToMany(mappedBy = "group")
    private List<Student> students = new ArrayList<>();
}
