package com.example.student_innovation.mapper;

import com.example.student_innovation.pojo.Task;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface TaskMapper {
    @Select("select *from student_innovation.Tasks where id=#{taskId}")
    Task findById(Integer taskId);

    void insert(Task task);

    @Update("UPDATE student_innovation.Tasks SET update_time=#{updateTime},is_finished=#{isFinished}")
    void update(Task task);
}
