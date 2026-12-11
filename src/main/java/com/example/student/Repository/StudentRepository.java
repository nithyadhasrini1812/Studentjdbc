package com.example.student.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.student.Modal.Student;

public interface StudentRepository 
                extends JpaRepository<Student, Integer> {
    
}
