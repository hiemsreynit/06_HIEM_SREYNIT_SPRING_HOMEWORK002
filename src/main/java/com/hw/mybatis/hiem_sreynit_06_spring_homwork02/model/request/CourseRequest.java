package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request;


import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Instructors;

public record CourseRequest(
        String courseName, String desc, Long instructorId
) {
}
