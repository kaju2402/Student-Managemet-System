package com.example.StudentInfo.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentDto {
    private Long pkStudentId;

    private long rollNo;
    private String name;
    private String department;
    private float marks;

}
