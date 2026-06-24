package com.example.student_innovation.mapper;

import com.example.student_innovation.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {
    @Select("SELECT * FROM student_innovation.Users WHERE account=#{account}")
    User findByAccount(String account);
}
