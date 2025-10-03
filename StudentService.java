package com.example.StudentInfo.Service;

import com.example.StudentInfo.Dto.StudentDto;

import java.util.List;

public interface StudentService {

    StudentDto createStudent(StudentDto studentDto);

    StudentDto getStudent(Long pkStudentId);

    List<StudentDto> getAllStudents();

    StudentDto updateStudent(Long pkStudentId, StudentDto studentDto);

   void deleteStudent(Long id);
}
