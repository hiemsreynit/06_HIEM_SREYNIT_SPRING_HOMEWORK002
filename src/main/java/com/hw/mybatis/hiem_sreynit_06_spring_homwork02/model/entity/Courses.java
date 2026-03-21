package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Courses {
    private Long courseId;
    private String courseName;
    private String desc;
    private Instructors instructorId;
}
