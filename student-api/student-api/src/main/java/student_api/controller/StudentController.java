package student_api.controller;

import student_api.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private List<Student> students = new ArrayList<>();

    @GetMapping
    public List<Student> getStudents() {
        return students;
    }

    @PostMapping
    public String addStudent(@RequestBody Student student) {
        students.add(student);
        return "Student Added";
    }

    @PutMapping("/{id}")
    public String updateStudent(
            @PathVariable Long id,
            @RequestBody Student updatedStudent) {

        for (Student s : students) {
            if (s.getId().equals(id)) {
                s.setName(updatedStudent.getName());
                s.setAge(updatedStudent.getAge());
                return "Student Updated";
            }
        }

        return "Student Not Found";
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        students.removeIf(s -> s.getId().equals(id));
        return "Student Deleted";
    }
}