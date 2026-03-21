package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.services.impl;

import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Courses;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Students;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request.StudentRequest;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.respository.StudentCoursesRepository;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.respository.StudentRepository;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.services.StudentServices;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentServices {

    public final StudentRepository studentRepository;
    public final StudentCoursesRepository studentCoursesRepository;

    public StudentServiceImpl(StudentRepository studentRepository, StudentCoursesRepository studentCoursesRepository) {
        this.studentRepository = studentRepository;
        this.studentCoursesRepository = studentCoursesRepository;
    }

    @Override
    public List<Students> getAllStudents(Integer page, Integer size) {

        Integer offset = size * (page - 1);

        return studentRepository.getAllStudents(offset, size);
    }

    @Override
    public Students getStudentById(Long studentId) {
        return studentRepository.getStudentById(studentId);
    }

    @Override
    public Students createStudent(StudentRequest request) {

        Students student = studentRepository.createStudent(request);

        if (!(request.courseId() == null) && !(request.courseId().isEmpty())) {
            for (Long courseId : request.courseId()) {
                studentCoursesRepository.insertStudentAndCourse(student.getStudentId(), courseId);
            }
        }
        return studentRepository.getStudentById(student.getStudentId());
    }

    @Override
    public void deleteStudentById(Long studentId) {
        studentRepository.deleteStudentById(studentId);
    }

    @Override
    public Students updateStudentById(Long studentId, StudentRequest request) {
        Students student = studentRepository.updateStudentById(studentId, request);
        if (!(request.courseId() == null) && !(request.courseId().isEmpty())) {
            studentCoursesRepository.deleteAllCourseByStudentId(studentId);
            for (Long courseId : request.courseId()) {
                studentCoursesRepository.insertStudentAndCourse(student.getStudentId(), courseId);
//                student.setCourses(newCourses);
            }
        }
        return studentRepository.getStudentById(student.getStudentId());
    }
}
