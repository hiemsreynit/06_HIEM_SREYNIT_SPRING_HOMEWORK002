package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiStudentResponse<T> {
    private Boolean success;
    private HttpStatus status;
    private String message;
    private T payload;
    private String timestamp;
}
