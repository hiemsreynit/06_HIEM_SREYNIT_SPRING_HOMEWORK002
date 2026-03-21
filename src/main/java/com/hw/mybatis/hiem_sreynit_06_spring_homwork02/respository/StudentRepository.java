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
            @Result(property = "phoneNumber", column = "phone_number"),
            @Result(property = "courses", column = "student_id", many = @Many(
                    select = "com.hw.mybatis.hiem_sreynit_06_spring_homwork02.respository.StudentCoursesRepository.getCourseByStudentId"
            ))
    })

    @Select("""
        SELECT * FROM students OFFSET #{offset} LIMIT #{size};
    """)
    List<Students> getAllStudents(Integer offset, Integer size);

    @ResultMap("studentMapper")
    @Select("""
            SELECT * FROM students WHERE student_id = #{studentId};
    """)
    Students getStudentById(Long studentId);

    @ResultMap("studentMapper")
    @Select("""
        INSERT INTO students VALUES (default, #{request.studentName}, #{request.email}, #{request.phoneNumber}) RETURNING *;
    """)
    Students createStudent(@Param("request") StudentRequest request);

    @ResultMap("studentMapper")
    @Select("""
        DELETE FROM students WHERE student_id = #{studentId}
    """)
    void deleteStudentById(Long studentId);

    @ResultMap("studentMapper")
    @Select("""
                UPDATE students SET student_name = #{req.studentName},
                                    email = #{req.email},
                                    phone_number = #{req.phoneNumber}
                                WHERE student_id = #{studentId} RETURNING *;
            """)
    Students updateStudentById(Long studentId,@Param("req") StudentRequest request);
}
