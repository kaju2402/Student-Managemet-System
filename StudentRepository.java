package com.example.StudentInfo.Repository;

import com.example.StudentInfo.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
