package com.example.student_innovation.mapper;

import com.example.student_innovation.pojo.Task;
import com.example.student_innovation.pojo.TaskStatus;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface TaskStatusMapper {
    @Insert("INSERT INTO student_innovation.TaskStatus(task_id, finished_path, now_point, task_status, direction, create_time, update_time) " +
            "VALUES (#{taskId}, #{finishedPath}, #{nowPoint}, #{taskStatus}, #{direction}, #{createTime}, #{updateTime})")
    void insert(TaskStatus taskStatus);

    @Select("Select *FROM student_innovation.TaskStatus WHERE task_id=#{taskId} ORDER BY create_time ")
    List<TaskStatus> findByTaskId(Integer taskId);

    @Update("UPDATE student_innovation.TaskStatus SET finished_path=#{finishedPath},now_point=#{nowPoint},task_status=#{taskStatus},update_time=#{updateTime} WHERE id=#{id}")
    void update(TaskStatus taskStatus);
}
