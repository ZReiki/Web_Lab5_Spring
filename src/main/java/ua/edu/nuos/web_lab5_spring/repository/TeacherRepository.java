package ua.edu.nuos.web_lab5_spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ua.edu.nuos.web_lab5_spring.model.Teacher;

import java.util.List;
import java.util.Optional;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    // запит 5: викладачі, які не курують жодної групи
    String WITHOUT_GROUPS = """
            SELECT t FROM Teacher t
            WHERE t.groups IS EMPTY
            ORDER BY t.lastName, t.firstName
            """;

    @Query("SELECT t FROM Teacher t ORDER BY t.lastName, t.firstName")
    List<Teacher> findAllSorted();

    @Query(WITHOUT_GROUPS)
    List<Teacher> findWithoutGroups();

    // для перевірки унікальності email
    Optional<Teacher> findByEmail(String email);
}
