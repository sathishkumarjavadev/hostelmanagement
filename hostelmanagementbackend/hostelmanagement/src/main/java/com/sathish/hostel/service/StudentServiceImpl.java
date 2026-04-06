package com.sathish.hostel.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathish.hostel.entity.Student;
import com.sathish.hostel.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository repo;

    // =========================
    // GET ALL STUDENTS
    // =========================
    @Override
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // =========================
    // SAVE STUDENT (NORMAL)
    // =========================
    @Override
    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    // =========================
    // DELETE STUDENT
    // =========================
    @Override
    public void deleteStudent(Long id) {
        repo.deleteById(id);
    }

    // =========================
    // ⭐ OCCUPIED BEDS (LIVE REPORT)
    // =========================
    @Override
    public List<String> getOccupiedBeds() {
        return repo.findAll()
                .stream()
                .map(Student::getBedNumber)
                .filter(bed -> bed != null && !bed.isEmpty())
                .distinct()
                .toList();
    }

    // =========================
    // ⭐ ASSIGN BED (CLICK SYSTEM)
    // =========================
    @Override
    public Student assignBed(Student student) {

        // 1️⃣ Check if bed already occupied
        boolean exists = repo.findAll()
                .stream()
                .anyMatch(s -> s.getBedNumber() != null &&
                        s.getBedNumber().equalsIgnoreCase(student.getBedNumber()));

        if (exists) {
            throw new RuntimeException("Bed already occupied!");
        }

        // 2️⃣ Save student with bed allocation
        return repo.save(student);
    }
}