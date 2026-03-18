package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.controller;

import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.TimeStampFormatter;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Instructors;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request.InstructorRequest;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.response.ApiInstructorResponse;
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
    public ResponseEntity<ApiInstructorResponse<List<Instructors>>> getAllInstructors(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size
    ) {
        List<Instructors> instructors = instructorServices.getAllInstructors(page, size);
        ApiInstructorResponse<List<Instructors>> response = ApiInstructorResponse.<List<Instructors>>
                builder().
                success(true).
                status(HttpStatus.OK).
                message("Instructors retrieved successfully.").
                payload(instructors).
                timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{instructor-id}")
    public ResponseEntity<ApiInstructorResponse<Instructors>> getInstructorById(
            @PathVariable("instructor-id") Integer instructorId
    ) {
        Instructors instructors = instructorServices.getInstructorById(instructorId);
        ApiInstructorResponse<Instructors> response = ApiInstructorResponse.<Instructors>
                builder().
                success(true).
                status(HttpStatus.OK).
                message("Instructors retrieved successfully.").
                payload(instructors).
                timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<ApiInstructorResponse<Instructors>> createInstructor(
            @RequestBody InstructorRequest request
    ) {
        Instructors newInstructor = instructorServices.creatInstructor(request);
        ApiInstructorResponse<Instructors> response = ApiInstructorResponse.<Instructors>
                builder().
                success(true).
                status(HttpStatus.CREATED).
                message("Instructor created successfully.").
                payload(newInstructor).
                timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{instructor-id}")
    public ResponseEntity<ApiInstructorResponse<Instructors>> deleteByI(
            @PathVariable("instructor-id") Integer instructorId
    ) {
        ApiInstructorResponse<Instructors> response;
        Instructors targetId = instructorServices.getInstructorById(instructorId);
        if (!(targetId == null)) {
            instructorServices.deleteById(instructorId);
            response = ApiInstructorResponse.<Instructors>builder().
                    success(true).
                    status(HttpStatus.OK).
                    message("Instructor deleted successfully.").
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        } else {
            response = ApiInstructorResponse.<Instructors>builder().
                    success(false).
                    status(HttpStatus.NOT_FOUND).
                    message("No instructors found with the given ID.").
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        }
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{instructor-id}")
    public ResponseEntity<ApiInstructorResponse<Instructors>> updateById(
            @PathVariable("instructor-id") Integer instructorId,
            @RequestBody InstructorRequest request
    ) {
        ApiInstructorResponse<Instructors> response;
        Instructors targetId = instructorServices.getInstructorById(instructorId);
        if (!(targetId == null)) {
            Instructors instructors = instructorServices.updateById(instructorId, request);
            response = ApiInstructorResponse.<Instructors>builder().
                    success(true).
                    status(HttpStatus.ACCEPTED).
                    message("Instructor updated successfully.").
                    payload(instructors).
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        } else {
            response = ApiInstructorResponse.<Instructors>builder().
                    success(false).
                    status(HttpStatus.NOT_FOUND).
                    message("No instructors found with the given ID.").
                    timestamp(TimeStampFormatter.formatter.format(Instant.now())).build();
        }
        return ResponseEntity.ok(response);
    }
}
