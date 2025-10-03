package com.example.StudentInfo.Dto;

import lombok.*;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResponseDto<T> {
    private String message;
    private T data;
    private boolean success;
    private HttpStatus errorCode; // this line for the error code

}
