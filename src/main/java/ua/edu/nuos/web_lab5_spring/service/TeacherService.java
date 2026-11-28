package ua.edu.nuos.web_lab5_spring.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.nuos.web_lab5_spring.model.Teacher;
import ua.edu.nuos.web_lab5_spring.repository.GroupRepository;
import ua.edu.nuos.web_lab5_spring.repository.TeacherRepository;

import java.util.List;
import java.util.Optional;

import static ua.edu.nuos.web_lab5_spring.service.FormUtils.emptyToNull;
import static ua.edu.nuos.web_lab5_spring.service.FormUtils.trim;

@Service
@RequiredArgsConstructor
public class TeacherService {
    private final TeacherRepository teacherRepository;
    private final GroupRepository groupRepository;

    public List<Teacher> findAll() {
        return teacherRepository.findAllSorted();
    }

    public Optional<Teacher> findById(Long id) {
        return teacherRepository.findById(id);
    }

    public List<Teacher> findWithoutGroups() {
        return teacherRepository.findWithoutGroups();
    }

    public long count() {
        return teacherRepository.count();
    }

    // email має бути унікальним: шукаємо іншого викладача з таким самим email
    public boolean isEmailTaken(Teacher teacher) {
        return teacherRepository.findByEmail(trim(teacher.getEmail()))
                .filter(other -> !other.getTeacherId().equals(teacher.getTeacherId()))
                .isPresent();
    }

    // Create або Update: якщо ID порожній — новий запис, інакше оновлення існуючого
    @Transactional
    public Teacher save(Teacher teacher) {
        if (teacher.getTeacherId() != null && !teacherRepository.existsById(teacher.getTeacherId())) {
            throw new IllegalArgumentException("Викладача для редагування не знайдено!");
        }
        teacher.setLastName(trim(teacher.getLastName()));
        teacher.setFirstName(trim(teacher.getFirstName()));
        teacher.setMiddleName(emptyToNull(teacher.getMiddleName()));
        teacher.setEmail(trim(teacher.getEmail()));
        teacher.setAcademicTitle(emptyToNull(teacher.getAcademicTitle()));
        teacher.setDegree(emptyToNull(teacher.getDegree()));
        return teacherRepository.save(teacher);
    }

    // Delete: викладача, який курує групу, видаляти не можна (у БД on delete restrict)
    @Transactional
    public Teacher delete(Long id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Викладача з ID " + id + " не знайдено!"));
        if (groupRepository.existsByCuratorTeacherId(id)) {
            throw new IllegalStateException("Викладача " + teacher.getFullName()
                    + " не можна видалити, поки він є куратором хоча б однієї групи!");
        }
        teacherRepository.delete(teacher);
        return teacher;
    }
}
