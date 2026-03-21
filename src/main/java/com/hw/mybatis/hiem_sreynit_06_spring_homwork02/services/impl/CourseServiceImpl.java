package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.services.impl;

import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Courses;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request.CourseRequest;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.respository.CourseRepository;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.services.CourseServices;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseServices {

    public final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<Courses> getAllCourses(Integer page, Integer size) {

        Integer offset = size * (page - 1);

        return courseRepository.getAllCourses(offset, size);
    }

    @Override
    public Courses getCourseById(Long courseId) {
        return courseRepository.getCourseById(courseId);
    }

    @Override
    public Courses createCourse(CourseRequest request) {
        return courseRepository.createCourse(request);
    }

    @Override
    public void deleteCourseById(Long courseId) {
        courseRepository.deleteCourseById(courseId);
    }

    @Override
    public Courses updateCourseById(Long courseId, CourseRequest request) {
        return courseRepository.updateCourseById(courseId, request);
    }
}
