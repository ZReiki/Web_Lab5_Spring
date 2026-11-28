package ua.edu.nuos.web_lab5_spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ua.edu.nuos.web_lab5_spring.model.AcademicGroup;
import ua.edu.nuos.web_lab5_spring.model.GroupStats;

import java.util.List;
import java.util.Optional;

public interface GroupRepository extends JpaRepository<AcademicGroup, Long> {
    // запит 2: групи, які курує вибраний викладач
    String BY_CURATOR = """
            SELECT g FROM AcademicGroup g
            JOIN FETCH g.curator c
            WHERE c.teacherId = :teacherId
            ORDER BY g.name
            """;

    // запит 3: статистика по групах — куратор, кількість студентів і староста
    String STATISTICS = """
            SELECT g.name AS groupName,
                   g.admissionYear AS admissionYear,
                   CONCAT(c.lastName, ' ', c.firstName) AS curator,
                   COUNT(s) AS studentsCount,
                   MAX(CASE WHEN s.headman = true THEN CONCAT(s.lastName, ' ', s.firstName) END) AS headman
            FROM AcademicGroup g
            JOIN g.curator c
            LEFT JOIN g.students s
            GROUP BY g.groupId, g.name, g.admissionYear, c.lastName, c.firstName
            ORDER BY g.name
            """;

    // запит 6: та сама статистика, але лише для груп вибраного року вступу
    String STATISTICS_BY_YEAR = """
            SELECT g.name AS groupName,
                   g.admissionYear AS admissionYear,
                   CONCAT(c.lastName, ' ', c.firstName) AS curator,
                   COUNT(s) AS studentsCount,
                   MAX(CASE WHEN s.headman = true THEN CONCAT(s.lastName, ' ', s.firstName) END) AS headman
            FROM AcademicGroup g
            JOIN g.curator c
            LEFT JOIN g.students s
            WHERE g.admissionYear = :year
            GROUP BY g.groupId, g.name, g.admissionYear, c.lastName, c.firstName
            ORDER BY g.name
            """;

    // join fetch одразу завантажує куратора, щоб показати його ПІБ у таблиці
    @Query("SELECT g FROM AcademicGroup g JOIN FETCH g.curator ORDER BY g.name")
    List<AcademicGroup> findAllWithCurator();

    @Query(BY_CURATOR)
    List<AcademicGroup> findByCurator(@Param("teacherId") Long teacherId);

    @Query(STATISTICS)
    List<GroupStats> getStatistics();

    @Query(STATISTICS_BY_YEAR)
    List<GroupStats> getStatisticsByYear(@Param("year") Integer year);

    // для перевірки унікальності шифру групи
    Optional<AcademicGroup> findByName(String name);

    // чи курує викладач хоча б одну групу (перевірка перед видаленням викладача)
    boolean existsByCuratorTeacherId(Long teacherId);
}
