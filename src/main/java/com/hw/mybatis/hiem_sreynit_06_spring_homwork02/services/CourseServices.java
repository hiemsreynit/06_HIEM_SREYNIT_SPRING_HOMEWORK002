package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.services;


import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Courses;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request.CourseRequest;

import java.util.List;

public interface CourseServices {

    List<Courses> getAllCourses(Integer page, Integer size);

    Courses getCourseById(Long courseId);

    Courses createCourse(CourseRequest request);

    void deleteCourseById(Long courseId);

    Courses updateCourseById(Long courseId, CourseRequest request);
}
