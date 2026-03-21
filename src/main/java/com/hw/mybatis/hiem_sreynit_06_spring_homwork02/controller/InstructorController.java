package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.controller;

import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.util.TimeStampFormatter;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Instructors;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request.InstructorRequest;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.response.ApiResponse;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.services.InstructorServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/v1/instructor")
public class InstructorController {

    public final InstructorServices instructorServices;

    public InstructorController(InstructorServices instructorServices) {
        this.instructorServices = instructorServices;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructors>>> getAllInstructors(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size
    ) {
        List<Instructors> instructors = instructorServices.getAllInstructors(page, size);
        ApiResponse<List<Instructors>> response = ApiResponse.<List<Instructors>>
                builder().
                success(true).
                status(HttpStatus.OK).
                message("Instructors retrieved successfully.").
                payload(instructors).
                timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Instructors>> getInstructorById(
            @PathVariable("instructor-id") Integer instructorId
    ) {
        Instructors instructors = instructorServices.getInstructorById(instructorId);
        if (!(instructors == null)) {
            return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.<Instructors>
                            builder().
                    success(true).
                    status(HttpStatus.OK).
                    message("Instructors retrieved successfully.").
                    payload(instructors).
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Instructors>
                            builder().
                    success(false).
                    status(HttpStatus.NOT_FOUND).
                    message("No Instructor found with given ID.").
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build());
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructors>> createInstructor(
            @RequestBody InstructorRequest request
    ) {
        Instructors newInstructor = instructorServices.creatInstructor(request);
        ApiResponse<Instructors> response = ApiResponse.<Instructors>
                builder().
                success(true).
                status(HttpStatus.CREATED).
                message("Instructor created successfully.").
                payload(newInstructor).
                timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Instructors>> deleteByI(
            @PathVariable("instructor-id") Integer instructorId
    ) {
        Instructors targetId = instructorServices.getInstructorById(instructorId);
        if (!(targetId == null)) {
            instructorServices.deleteById(instructorId);
            return ResponseEntity.ok(ApiResponse.<Instructors>builder().
                    success(true).
                    status(HttpStatus.OK).
                    message("Instructor deleted successfully.").
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Instructors>builder().
                    success(false).
                    status(HttpStatus.NOT_FOUND).
                    message("No instructors found with the given ID.").
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build());
        }
    }

    @PutMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Instructors>> updateById(
            @PathVariable("instructor-id") Integer instructorId,
            @RequestBody InstructorRequest request
    ) {
        Instructors targetId = instructorServices.getInstructorById(instructorId);
        if (!(targetId == null)) {
            Instructors instructors = instructorServices.updateById(instructorId, request);
            return ResponseEntity.ok(ApiResponse.<Instructors>builder().
                    success(true).
                    status(HttpStatus.ACCEPTED).
                    message("Instructor updated successfully.").
                    payload(instructors).
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Instructors>builder().
                    success(false).
                    status(HttpStatus.NOT_FOUND).
                    message("No instructors found with the given ID.").
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build());
        }
    }
}
