package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiInstructorResponse<T> {
    private Boolean success;
    private HttpStatus status;
    private String message;
    private T payload;
    private String timestamp;
}
