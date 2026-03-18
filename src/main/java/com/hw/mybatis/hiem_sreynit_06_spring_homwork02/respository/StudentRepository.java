package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.respository;

import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Students;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request.StudentRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentRepository {

    @Results(id = "studentMapper", value = {
            @Result(property = "studentId", column = "student_id"),
            @Result(property = "studentName", column = "student_name"),
            @Result(property = "phoneNumber", column = "phone_number")
    })

    @Select("""
        SELECT * FROM students OFFSET #{offset} LIMIT #{size};
    """)
    List<Students> getAllStudents(Integer offset, Integer size);

    @ResultMap("studentMapper")
    @Select("""
            SELECT * FROM students WHERE student_id = #{studentId}
    """)
    Students getStudentById(Integer studentId);

    @ResultMap("studentMapper")
    @Select("""
        INSERT INTO students VALUES (default, #{request.studentName}, #{request.email}, #{request.phoneNumber}, #{request.courseId}) RETURNING *;
    """)
    Students createStudent(@Param("request") StudentRequest request);
}
