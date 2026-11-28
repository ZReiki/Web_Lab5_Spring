package ua.edu.nuos.web_lab5_spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ua.edu.nuos.web_lab5_spring.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // запит 1: студенти вибраної групи
    String BY_GROUP = """
            SELECT s FROM Student s
            JOIN FETCH s.group g
            WHERE g.groupId = :groupId
            ORDER BY s.lastName, s.firstName
            """;

    // запит 4: пошук студентів за частиною прізвища
    String SEARCH_BY_LAST_NAME = """
            SELECT s FROM Student s
            JOIN FETCH s.group g
            WHERE LOWER(s.lastName) LIKE LOWER(CONCAT('%', :part, '%'))
            ORDER BY s.lastName, s.firstName
            """;

    // join fetch одразу завантажує групу, щоб показати її шифр у таблиці
    @Query("SELECT s FROM Student s JOIN FETCH s.group g ORDER BY g.name, s.lastName, s.firstName")
    List<Student> findAllWithGroup();

    @Query(BY_GROUP)
    List<Student> findByGroupId(@Param("groupId") Long groupId);

    @Query(SEARCH_BY_LAST_NAME)
    List<Student> searchByLastName(@Param("part") String part);

    // для перевірки унікальності email і номера квитка
    Optional<Student> findByEmail(String email);

    Optional<Student> findByStudentCardNo(String studentCardNo);

    // чи є в групі студенти (перевірка перед видаленням групи)
    boolean existsByGroupGroupId(Long groupId);
}
