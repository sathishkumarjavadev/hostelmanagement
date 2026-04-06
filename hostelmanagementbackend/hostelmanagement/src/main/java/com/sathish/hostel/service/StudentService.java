package com.sathish.hostel.service;

import java.util.List;
import com.sathish.hostel.entity.Student;

public interface StudentService {

    List<Student> getAllStudents();

    Student saveStudent(Student s);

    void deleteStudent(Long id);
Student assignBed(Student student);
    List<String> getOccupiedBeds();
}