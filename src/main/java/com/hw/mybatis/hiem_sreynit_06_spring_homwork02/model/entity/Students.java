package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Students {
    private Long studentId;
    private String studentName;
    private String email;
    private String phoneNumber;
    private List<Courses> courseId;
}
