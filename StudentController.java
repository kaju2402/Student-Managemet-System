package com.example.StudentInfo.Controller;

import com.example.StudentInfo.Dto.ResponseDto;
import com.example.StudentInfo.Dto.StudentDto;
import com.example.StudentInfo.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Student/api")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto<StudentDto>> createStudent(@RequestBody StudentDto studentDto) {
        ResponseDto<StudentDto> responseDto = new ResponseDto<>();

        StudentDto createStudent = studentService.createStudent(studentDto);

        // Set success response details
        responseDto.setMessage("Student created successfully");
        responseDto.setSuccess(true);
        responseDto.setErrorCode(HttpStatus.CREATED);
        responseDto.setData(createStudent);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @GetMapping("/{pkStudentId}")
    public ResponseEntity<ResponseDto<StudentDto>> getStudentById(@PathVariable Long pkStudentId) {
        StudentDto studentDto = studentService.getStudent(pkStudentId);

        ResponseDto<StudentDto> responseDto = new ResponseDto<>();
        responseDto.setMessage("Student fetched successfully");
        responseDto.setData(studentDto);
        responseDto.setSuccess(true);
        responseDto.setErrorCode(HttpStatus.OK);

        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/all")
    public ResponseEntity<ResponseDto<List<StudentDto>>> getAllStudents() {
        List<StudentDto> studentDtoList = studentService.getAllStudents();

        ResponseDto<List<StudentDto>> response = new ResponseDto<>(
                "Student list fetched successfully",
                studentDtoList, true, null // No error code since this is a success
        );

        return ResponseEntity.ok(response);
    }
    @PutMapping("/update/{pkStudentId}")
    public ResponseEntity<ResponseDto<StudentDto>> updateStudent(
            @PathVariable Long pkStudentId,
            @RequestBody StudentDto studentDto) {

        StudentDto updatedStudent = studentService.updateStudent(pkStudentId, studentDto);

        ResponseDto<StudentDto> responseDto = new ResponseDto<>(
                "Student updated successfully",
                updatedStudent,
                true,
                HttpStatus.OK
        );

        return ResponseEntity.ok(responseDto);
    }

    @DeleteMapping("/delete/{pkStudentId}")
    public ResponseEntity<ResponseDto<String>> deleteStudent(@PathVariable Long pkStudentId) {
        studentService.deleteStudent(pkStudentId);

        ResponseDto<String> responseDto = new ResponseDto<>(
                "Student deleted successfully",
                null,
                true,
                HttpStatus.OK
        );

        return ResponseEntity.ok(responseDto);
    }


}
