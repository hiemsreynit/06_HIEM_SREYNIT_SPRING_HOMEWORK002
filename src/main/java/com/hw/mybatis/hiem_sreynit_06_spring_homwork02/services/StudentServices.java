package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.services;

import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Students;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request.StudentRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentServices {
    List<Students> getAllStudents(Integer page, Integer size);

    Students getStudentById(Long studentId);

    Students createStudent(StudentRequest request);

    void deleteStudentById(Long studentId);

    Students updateStudentById(Long studentId, StudentRequest request);
}
