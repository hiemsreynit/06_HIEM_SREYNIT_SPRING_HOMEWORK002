package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.services;

import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Instructors;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request.InstructorRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface InstructorServices {
    List<Instructors> getAllInstructors(Integer page, Integer size);

    Instructors getInstructorById(Integer instructorId);

    Instructors creatInstructor(InstructorRequest request);

    void deleteById(Integer instructorId);

    Instructors updateById(Integer instructorId, InstructorRequest request);
}
