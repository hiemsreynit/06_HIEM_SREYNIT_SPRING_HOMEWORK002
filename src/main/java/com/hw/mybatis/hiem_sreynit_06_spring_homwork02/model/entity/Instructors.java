package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Instructors {
    private Long instructorId;
    private String instructorName;
    private String email;
}
