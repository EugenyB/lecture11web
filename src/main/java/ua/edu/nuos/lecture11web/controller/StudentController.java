package ua.edu.nuos.lecture11web.controller;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.edu.nuos.lecture11web.model.Student;
import ua.edu.nuos.lecture11web.service.StudentService;

import java.util.Optional;

@Controller
@RequestMapping("/")
@AllArgsConstructor
public class StudentController {

    private StudentService studentService;

    @GetMapping("/students")
    public String students(Model model) {
        model.addAttribute("students", studentService.getStudents());
        return "students";
    }

    @GetMapping("/add_student")
    public String addStudent(Model model) {
        model.addAttribute("student", new Student());
        return "student";
    }

    @PostMapping("/add_student")
    public String addStudent(@RequestParam String name, @RequestParam int age, @RequestParam double rating) {
        studentService.addStudent(name, age, rating);
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {
        Optional<Student> student = studentService.findStudent(id);
        if (student.isPresent()) {
            model.addAttribute("student", student.get());
            return "student";
        } else {
            return "redirect:/students";
        }
    }

    @PostMapping("/update")
    public String updateStudent(@RequestParam Long id, @RequestParam String name, @RequestParam int age, @RequestParam double rating) {
        studentService.updateStudent(new Student(id, name, age, rating));
        return "redirect:/students";
    }
}
