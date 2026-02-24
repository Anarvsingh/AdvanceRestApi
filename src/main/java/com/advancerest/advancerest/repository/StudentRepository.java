package com.advancerest.advancerest.repository;

import com.advancerest.advancerest.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}

