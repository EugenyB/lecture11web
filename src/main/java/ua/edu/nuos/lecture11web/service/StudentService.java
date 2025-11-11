package ua.edu.nuos.lecture11web.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ua.edu.nuos.lecture11web.model.Student;
import ua.edu.nuos.lecture11web.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    public void addStudent(String name, int age, double rating) {
        Student student = new Student();
        student.setName(name);
        student.setAge(age);
        student.setRating(rating);
        studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public Optional<Student> findStudent(Long id) {
        return studentRepository.findById(id);
    }

    public void updateStudent(Student student) {
        studentRepository.save(student);
    }
}
