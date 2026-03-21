package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.controller;


import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Courses;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request.CourseRequest;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.response.ApiResponse;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.services.CourseServices;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.util.TimeStampFormatter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/v1/courses")
public class CourseController {

    public final CourseServices courseServices;

    public CourseController(CourseServices courseServices) {
        this.courseServices = courseServices;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Courses>>> getAllCourses(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size
    ) {
        List<Courses> courses = courseServices.getAllCourses(page, size);
        ApiResponse<List<Courses>> response = ApiResponse.<List<Courses>>builder().
                success(true).
                status(HttpStatus.OK).
                message("Courses retrieved successfully.").
                payload(courses).
                timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Courses>> getCourseById(
            @PathVariable("course-id") Long courseId
    ) {
        Courses course = courseServices.getCourseById(courseId);
        if (!(course == null)) {
            return ResponseEntity.ok(ApiResponse.<Courses>builder().
                    success(true).
                    status(HttpStatus.FOUND).
                    message("Course retrieved successfully.").
                    payload(course).
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Courses>builder().
                    success(false).
                    status(HttpStatus.NOT_FOUND).
                    message("No Course found with the given ID.").
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build());
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Courses>> createCourse(
            @RequestBody CourseRequest request
    ) {
        Courses newCourse = courseServices.createCourse(request);
        ApiResponse<Courses> response = ApiResponse.<Courses>builder().
                success(true).
                status(HttpStatus.CREATED).
                message("Course created successfully.").
                payload(newCourse).
                timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Courses>> deletedCourseById(
            @PathVariable("course-id") Long courseId
    ) {
        Courses targetId = courseServices.getCourseById(courseId);
        if (!(targetId == null)) {
            courseServices.deleteCourseById(courseId);
            return ResponseEntity.ok(ApiResponse.<Courses>builder().
                    success(true).
                    status(HttpStatus.OK).
                    message("Course deleted successfully.").
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build()
            );
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Courses>builder().
                    success(false).
                    status(HttpStatus.NOT_FOUND).
                    message("No Course found with the given ID.").
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build()
            );
        }
    }

    @PutMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Courses>> updateCourseById (
            @PathVariable("course-id") Long courseId,
            @RequestBody CourseRequest request
    ) {
       if (!(courseServices.getCourseById(courseId) == null)) {
           Courses course = courseServices.updateCourseById(courseId, request);
           return ResponseEntity.ok(ApiResponse.<Courses>builder().
                success(true).
                status(HttpStatus.ACCEPTED).
                message("Course updated successfully.").
                payload(course).
                timestamp(TimeStampFormatter.formatter.format(Instant.now())).build());
       } else {
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                   ApiResponse.<Courses>builder().
                   success(false).
                   status(HttpStatus.NOT_FOUND).
                   message("No course found with given ID.").
                   timestamp(TimeStampFormatter.formatter.format(Instant.now())).build());
       }
    }
}
