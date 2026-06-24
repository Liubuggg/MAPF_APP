package com.example.student_innovation.mapper;

import com.example.student_innovation.pojo.Item;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ItemMapper {
    @Select("SELECT *FROM student_innovation.Items ")
    List<Item> selectAll();

    @Select("SELECT *FROM student_innovation.Items WHERE id=#{itemId}")
    Item findById(Integer itemId);
}
