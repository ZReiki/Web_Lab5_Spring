package ua.edu.nuos.web_lab5_spring.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.nuos.web_lab5_spring.model.AcademicGroup;
import ua.edu.nuos.web_lab5_spring.model.GroupStats;
import ua.edu.nuos.web_lab5_spring.model.Teacher;
import ua.edu.nuos.web_lab5_spring.repository.GroupRepository;
import ua.edu.nuos.web_lab5_spring.repository.StudentRepository;
import ua.edu.nuos.web_lab5_spring.repository.TeacherRepository;

import java.util.List;
import java.util.Optional;

import static ua.edu.nuos.web_lab5_spring.service.FormUtils.emptyToNull;
import static ua.edu.nuos.web_lab5_spring.service.FormUtils.trim;

@Service
@RequiredArgsConstructor
public class GroupService {
    private final GroupRepository groupRepository;
    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;

    public List<AcademicGroup> findAll() {
        return groupRepository.findAllWithCurator();
    }

    public Optional<AcademicGroup> findById(Long id) {
        return groupRepository.findById(id);
    }

    public List<AcademicGroup> findByCurator(Long teacherId) {
        return groupRepository.findByCurator(teacherId);
    }

    public List<GroupStats> getStatistics() {
        return groupRepository.getStatistics();
    }

    public List<GroupStats> getStatisticsByYear(Integer year) {
        return groupRepository.getStatisticsByYear(year);
    }

    public long count() {
        return groupRepository.count();
    }

    // шифр групи має бути унікальним
    public boolean isNameTaken(AcademicGroup group) {
        return groupRepository.findByName(trim(group.getName()))
                .filter(other -> !other.getGroupId().equals(group.getGroupId()))
                .isPresent();
    }

    // Create або Update; куратор приходить із форми як ID, тут підставляємо сам об'єкт викладача
    @Transactional
    public AcademicGroup save(AcademicGroup group, Long curatorId) {
        if (group.getGroupId() != null && !groupRepository.existsById(group.getGroupId())) {
            throw new IllegalArgumentException("Групу для редагування не знайдено!");
        }
        Teacher curator = teacherRepository.findById(curatorId)
                .orElseThrow(() -> new IllegalArgumentException("Вибраного куратора не знайдено!"));

        group.setCurator(curator);
        group.setName(trim(group.getName()));
        group.setSpecialtyCode(emptyToNull(group.getSpecialtyCode()));
        group.setDepartmentName(emptyToNull(group.getDepartmentName()));
        return groupRepository.save(group);
    }

    // Delete: групу зі студентами видаляти не можна (у БД on delete restrict)
    @Transactional
    public AcademicGroup delete(Long id) {
        AcademicGroup group = groupRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Групу з ID " + id + " не знайдено!"));
        if (studentRepository.existsByGroupGroupId(id)) {
            throw new IllegalStateException("Групу " + group.getName() + " не можна видалити, поки в ній є студенти!");
        }
        groupRepository.delete(group);
        return group;
    }
}
