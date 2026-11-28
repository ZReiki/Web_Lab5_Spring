package ua.edu.nuos.web_lab5_spring.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.nuos.web_lab5_spring.model.AcademicGroup;
import ua.edu.nuos.web_lab5_spring.model.Student;
import ua.edu.nuos.web_lab5_spring.repository.GroupRepository;
import ua.edu.nuos.web_lab5_spring.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

import static ua.edu.nuos.web_lab5_spring.service.FormUtils.emptyToNull;
import static ua.edu.nuos.web_lab5_spring.service.FormUtils.trim;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;

    public List<Student> findAll() {
        return studentRepository.findAllWithGroup();
    }

    public List<Student> findByGroup(Long groupId) {
        return studentRepository.findByGroupId(groupId);
    }

    public List<Student> searchByLastName(String part) {
        return studentRepository.searchByLastName(part.trim());
    }

    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    public long count() {
        return studentRepository.count();
    }

    public boolean isEmailTaken(Student student) {
        return studentRepository.findByEmail(trim(student.getEmail()))
                .filter(other -> !other.getStudentId().equals(student.getStudentId()))
                .isPresent();
    }

    // порожній номер квитка не перевіряємо: null-значень у стовпці unique може бути кілька
    public boolean isCardTaken(Student student) {
        String cardNo = emptyToNull(student.getStudentCardNo());
        if (cardNo == null) {
            return false;
        }
        return studentRepository.findByStudentCardNo(cardNo)
                .filter(other -> !other.getStudentId().equals(student.getStudentId()))
                .isPresent();
    }

    // Create або Update; група приходить із форми як ID
    @Transactional
    public Student save(Student student, Long groupId) {
        if (student.getStudentId() != null && !studentRepository.existsById(student.getStudentId())) {
            throw new IllegalArgumentException("Студента для редагування не знайдено!");
        }
        AcademicGroup group = groupRepository.findById(groupId)
                .orElseThrow(() -> new IllegalArgumentException("Вибраної групи не знайдено!"));

        student.setGroup(group);
        student.setLastName(trim(student.getLastName()));
        student.setFirstName(trim(student.getFirstName()));
        student.setMiddleName(emptyToNull(student.getMiddleName()));
        student.setEmail(trim(student.getEmail()));
        student.setStudentCardNo(emptyToNull(student.getStudentCardNo()));
        return studentRepository.save(student);
    }

    @Transactional
    public Student delete(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Студента з ID " + id + " не знайдено!"));
        studentRepository.delete(student);
        return student;
    }
}
