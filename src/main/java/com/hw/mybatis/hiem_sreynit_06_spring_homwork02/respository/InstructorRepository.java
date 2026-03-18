package com.hw.mybatis.hiem_sreynit_06_spring_homwork02.respository;


import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.entity.Instructors;
import com.hw.mybatis.hiem_sreynit_06_spring_homwork02.model.request.InstructorRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface InstructorRepository {

    @Results(id = "instructorMapper", value = {
            @Result(property = "instructorId", column = "instructor_id"),
            @Result(property = "instructorName", column = "instructor_name")
    })

    @Select("""
        SELECT * FROM instructors OFFSET #{offset} LIMIT #{size}
    """)
    List<Instructors> getAllInstructors(Integer offset, Integer size);

    @ResultMap("instructorMapper")
    @Select("""
        SELECT * FROM instructors WHERE instructor_id = #{instructorId}
    """)
    Instructors getInstructorById(Integer instructorId);

    @ResultMap("instructorMapper")
    @Select("""
        INSERT INTO instructors VALUES (default, #{request.instructorName}, #{request.email}) RETURNING *;
    """)
    Instructors createInstructor(@Param("request") InstructorRequest request);

    @Select("""
        DELETE FROM instructors WHERE instructor_id = #{instructorId} RETURNING *;
    """)
    void deleteById(Integer instructorId);

    @ResultMap("instructorMapper")
    @Select("""
        UPDATE instructors SET instructor_name = #{request.instructorName}, email = #{request.email} WHERE instructor_id = #{instructorId};
   """)
    void updateById(@Param("request") InstructorRequest request, Integer instructorId);
}
