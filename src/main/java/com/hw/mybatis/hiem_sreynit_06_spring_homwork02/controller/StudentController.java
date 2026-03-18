package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.controller;

import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.TimeStampFormatter;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Students;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request.StudentRequest;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.response.ApiInstructorResponse;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.response.ApiStudentResponse;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.services.StudentServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/v1/students")
public class StudentController {

    public final StudentServices studentServices;


    public StudentController(StudentServices studentServices) {
        this.studentServices = studentServices;
    }

    @GetMapping
    public ResponseEntity<ApiStudentResponse<List<Students>>> getAllStudents(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size
    ) {
        List<Students> students = studentServices.getAllStudents(page, size);
        ApiStudentResponse<List<Students>> response = ApiStudentResponse.<List<Students>>builder().
                success(true).
                status(HttpStatus.OK).
                message("Students retrieved successfully.").
                payload(students).
                timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{student-id}")
    public ResponseEntity<ApiStudentResponse<Students>> getStudentById(
            @PathVariable("student-id") Integer studentId
    ) {
        Students student = studentServices.getStudentById(studentId);
        ApiStudentResponse<Students> response;
        if (!(student == null)) {
             response = ApiStudentResponse.<Students>builder()
                .success(true).
                status(HttpStatus.FOUND).
                message("Student retrieved successfully.").
                payload(student).
                timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        } else {
            response = ApiStudentResponse.<Students>builder()
                    .success(false).
                    status(HttpStatus.NOT_FOUND).
                    message("No Student found with the given ID.").
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiStudentResponse<Students>> createStudent(
            @RequestBody StudentRequest request
    ) {
        Students newStudent = studentServices.createStudent(request);
        ApiStudentResponse<Students> response = ApiStudentResponse.<Students>builder().
                success(true).
                status(HttpStatus.CREATED).
                message("Student created successfully.").
                payload(newStudent).
                timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
