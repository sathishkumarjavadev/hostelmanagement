package com.sathish.hostel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sathish.hostel.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}