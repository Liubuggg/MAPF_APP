package com.example.student_innovation.service;

import com.example.student_innovation.pojo.Task;
import com.example.student_innovation.result.Result;

public interface TaskService {
    Task findById(Integer taskId);

    Result createTask(Task task);

    Result getTaskStatus(Integer taskId);

    Result hasDelivery(Integer taskId);

    Result hasReceive(Integer taskId);
}
