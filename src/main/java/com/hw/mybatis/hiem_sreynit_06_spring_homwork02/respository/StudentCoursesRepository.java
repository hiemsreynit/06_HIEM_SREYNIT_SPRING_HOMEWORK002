package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.respository;


import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Courses;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentCoursesRepository {

    @Results(id = "studentCourseMapper", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "courseName", column = "course_name"),
            @Result(property = "desc", column = "description"),
            @Result(property = "instructorId", column = "instructor_id", one = @One(
                    select = "com.hw.mybatis.hiem_sreynit_06_spring_homwork02.respository.InstructorRepository.getInstructorById"
            ))
    })

    @Select("""
        SELECT * FROM student_courses sc
        INNER JOIN courses c ON sc.course_id = c.course_id
        WHERE student_id = #{studentId.studentId};
    """)
    List<Courses> getCourseByStudentId(@Param("studentId") Long studentId);

    @ResultMap("studentCourseMapper")
    @Select("""
        INSERT INTO student_courses VALUES (#{studentId}, #{courseId}) RETURNING *;
    """)
    List<Courses> insertStudentAndCourse(Long studentId, Long courseId);

    @ResultMap("studentCourseMapper")
    @Delete("""
        DELETE FROM student_courses WHERE student_id = #{studentId};
    """)
    void deleteAllCourseByStudentId(Long studentId);
}
