package com.example.demo.controller;

import com.example.demo.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students") 
public class StudentController {

    private List<Student> students = new ArrayList<>();
    private long nextId = 1;


    public StudentController() {
        students.add(new Student(nextId++, "Alice", "Computer Science"));
        students.add(new Student(nextId++, "Bob", "Physics"));
    }


    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }


    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable long id) {
        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst()
                .orElse(null);
    }


    @PostMapping
    public Student createStudent(@RequestBody Student newStudent) {
        newStudent.setId(nextId++);
        students.add(newStudent);
        return newStudent;
    }


    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable long id, @RequestBody Student updatedStudent) {
        Student existingStudent = getStudentById(id);
        if (existingStudent != null) {
            existingStudent.setName(updatedStudent.getName());
            existingStudent.setCourse(updatedStudent.getCourse());
            return existingStudent;
        }
        return null;
    }


    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable long id) {
        boolean removed = students.removeIf(student -> student.getId() == id);
        if (removed) {
            return "Student with ID " + id + " deleted successfully.";
        }
        return "Student with ID " + id + " not found.";
    }
}