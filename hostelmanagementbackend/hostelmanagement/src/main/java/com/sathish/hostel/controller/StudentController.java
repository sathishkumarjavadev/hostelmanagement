package com.sathish.hostel.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sathish.hostel.entity.Student;
import com.sathish.hostel.service.StudentService;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    // ⭐ THIS WAS MISSING (MAIN ERROR FIX)
    @Autowired
    private StudentService studentService;

    // =====================
    // GET ALL STUDENTS
    // =====================
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // =====================
    // ADD STUDENT
    // =====================
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    // =====================
    // ASSIGN BED (CLICK SYSTEM)
    // =====================
    @PostMapping("/assign-bed")
    public Student assignBed(@RequestBody Student student) {
        return studentService.assignBed(student);
    }

    // =====================
    // DELETE STUDENT
    // =====================
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }
}