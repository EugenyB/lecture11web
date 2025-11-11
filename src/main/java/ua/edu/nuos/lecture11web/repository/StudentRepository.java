package ua.edu.nuos.lecture11web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.nuos.lecture11web.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}