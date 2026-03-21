package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.controller;

import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Students;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request.StudentRequest;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.response.ApiResponse;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.services.StudentServices;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.util.TimeStampFormatter;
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
    public ResponseEntity<ApiResponse<List<Students>>> getAllStudents(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size
    ) {
        List<Students> students = studentServices.getAllStudents(page, size);
        ApiResponse<List<Students>> response = ApiResponse.<List<Students>>builder().
                success(true).
                status(HttpStatus.OK).
                message("Students retrieved successfully.").
                payload(students).
                timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Students>> getStudentById(
            @PathVariable("student-id") Long studentId
    ) {
        Students student = studentServices.getStudentById(studentId);
        if (!(student == null)) {
            return ResponseEntity.ok(ApiResponse.<Students>builder()
                    .success(true).
                    status(HttpStatus.FOUND).
                    message("Student retrieved successfully.").
                    payload(student).
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Students>builder()
                    .success(false).
                    status(HttpStatus.NOT_FOUND).
                    message("No Student found with the given ID.").
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build());
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Students>> createStudent(
            @RequestBody StudentRequest request
    ) {
        Students newStudent = studentServices.createStudent(request);
        ApiResponse<Students> response = ApiResponse.<Students>builder().
                success(true).
                status(HttpStatus.CREATED).
                message("Student created successfully.").
                payload(newStudent).
                timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Students>> deleteStudentById(
            @PathVariable("student-id") Long studentId
    ) {
        Students student = studentServices.getStudentById(studentId);
        if (!(student == null)) {
            studentServices.deleteStudentById(studentId);
            return ResponseEntity.ok(ApiResponse.<Students>builder().
                    success(true).
                    status(HttpStatus.OK).
                    message("Student deleted successfully.").
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build()
            );
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    ApiResponse.<Students>builder().
                            success(false).
                            status(HttpStatus.NOT_FOUND).
                            message("No Student found with the given ID.").
                            timestamp(TimeStampFormatter.formatter.format(Instant.now())).build()
            );
        }
    }

    @PutMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Students>> updateStudentById (
            @PathVariable("student-id") Long studentId,
            @RequestBody StudentRequest request
    ) {
        Students student = studentServices.getStudentById(studentId);
        if (!(student == null)) {
            student = studentServices.updateStudentById(studentId, request);
            return ResponseEntity.ok(ApiResponse.<Students>builder().
                    success(true).
                    status(HttpStatus.OK).
                    message("Student updated successfully.").
                    payload(student).
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build()
                    );
        } else {
            return ResponseEntity.ok(ApiResponse.<Students>builder().
                    success(false).
                    status(HttpStatus.NOT_FOUND).
                    message("No Student found with given ID.").
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build()
            );
        }
    }

}
