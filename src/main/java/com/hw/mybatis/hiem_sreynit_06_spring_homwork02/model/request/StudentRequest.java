package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request;

import java.util.List;

public record StudentRequest(String studentName, String email, String phoneNumber, List<Long> courseId) {
}
