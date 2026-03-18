package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.services.impl;

import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Students;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request.StudentRequest;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.respository.StudentRepository;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.services.StudentServices;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentServices {

    public final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Students> getAllStudents(Integer page, Integer size) {

        Integer offset = size * (page - 1);

        return studentRepository.getAllStudents(offset, size);
    }

    @Override
    public Students getStudentById(Integer studentId) {
        return studentRepository.getStudentById(studentId);
    }

    @Override
    public Students createStudent(StudentRequest request) {
        return studentRepository.createStudent(request);
    }
}
