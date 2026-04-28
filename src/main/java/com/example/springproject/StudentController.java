package com.example.springproject;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    // Student class
    public static class Student {
        private int id;
        private String name;
        private String course;
        private String email;

        public Student() {}

        public Student(int id, String name, String course, String email) {
            this.id = id;
            this.name = name;
            this.course = course;
            this.email = email;
        }

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getCourse() { return course; }
        public void setCourse(String course) { this.course = course; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    private final List<Student> students = new ArrayList<>();

    public StudentController() {
        students.add(new Student(100, "Raj", "ISE", "durga@gmail.com"));
        students.add(new Student(101, "Raj1", "CSE", "durga1@gmail.com"));
        students.add(new Student(102, "Raj2", "ECE", "durga2@gmail.com"));
    }

    // GET all
    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    // GET by id
    @GetMapping("/{id}")
    public ResponseEntity<Object> getStudent(@PathVariable int id) {

        Optional<Student> student = students.stream()
                .filter(s -> s.getId() == id)
                .findFirst();

        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Student with id " + id + " not found");
        }
    }

    // POST
    @PostMapping
    public ResponseEntity<String> addStudent(@RequestBody Student s) {

        boolean exists = students.stream()
                .anyMatch(st -> st.getId() == s.getId());

        if (exists) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Student already exists");
        }

        students.add(s);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Student added");
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(@PathVariable int id, @RequestBody Student s) {

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                s.setId(id);
                students.set(i, s);
                return ResponseEntity.ok("Updated");
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Student not found");
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {

        boolean removed = students.removeIf(s -> s.getId() == id);

        if (removed) {
            return ResponseEntity.ok("Deleted");
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Student not found");
    }
}