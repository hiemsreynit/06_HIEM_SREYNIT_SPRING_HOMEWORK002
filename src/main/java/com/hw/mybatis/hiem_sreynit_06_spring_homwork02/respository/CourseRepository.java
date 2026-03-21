package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.respository;

import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Courses;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request.CourseRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CourseRepository {

    @Results(id = "courseMapper", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "courseName", column = "course_name"),
            @Result(property = "desc", column = "description"),
            @Result(property = "instructorId", column = "instructor_id", one = @One(
                    select = "com.hw.mybatis.hiem_sreynit_06_spring_homwork02.respository.InstructorRepository.getInstructorById"
            ))
    })

    @Select("""
        SELECT * FROM courses OFFSET #{offset} LIMIT #{size};
    """)
    List<Courses> getAllCourses(Integer offset, Integer size);


    @ResultMap("courseMapper")
    @Select("""
        SELECT * FROM courses WHERE course_id = #{courseId}
    """)
    Courses getCourseById(Long courseId);


    @ResultMap("courseMapper")
    @Select("""
        INSERT INTO courses VALUES (default, #{req.courseName}, #{req.desc}, #{req.instructorId}) RETURNING *;
    """)
    Courses createCourse(@Param("req") CourseRequest request);


    @ResultMap("courseMapper")
    @Select("""
        DELETE FROM courses WHERE course_id = #{courseId};
    """)
    void deleteCourseById(Long courseId);


    @ResultMap("courseMapper")
    @Select("""
        UPDATE courses SET course_name = #{req.courseName}, description = #{req.desc}, instructor_id = #{req.instructorId}
        WHERE course_id = #{courseId} RETURNING *;
    """)
    Courses updateCourseById(Long courseId, @Param("req") CourseRequest request);
}
