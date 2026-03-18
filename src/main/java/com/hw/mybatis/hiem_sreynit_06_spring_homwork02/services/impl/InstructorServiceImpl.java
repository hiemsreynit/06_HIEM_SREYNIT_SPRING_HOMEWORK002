package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.services.impl;

import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Instructors;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request.InstructorRequest;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.respository.InstructorRepository;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.services.InstructorServices;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorServiceImpl implements InstructorServices {

    public final InstructorRepository instructorRepository;

    public InstructorServiceImpl(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    @Override
    public List<Instructors> getAllInstructors(Integer page, Integer size) {
        Integer offset = size * (page - 1);
        return instructorRepository.getAllInstructors(offset, size);
    }

    @Override
    public Instructors getInstructorById(Integer instructorId) {
        return instructorRepository.getInstructorById(instructorId);
    }

    @Override
    public Instructors creatInstructor(InstructorRequest request) {
        return instructorRepository.createInstructor(request);
    }

    @Override
    public void deleteById(Integer instructorId) {
        instructorRepository.deleteById(instructorId);
    }

    @Override
    public Instructors updateById(Integer instructorId, InstructorRequest request) {
        instructorRepository.updateById(request, instructorId);
        return instructorRepository.getInstructorById(instructorId);
    }
}
