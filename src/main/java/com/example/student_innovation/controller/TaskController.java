package com.example.student_innovation.controller;

import com.example.student_innovation.pojo.Task;
import com.example.student_innovation.result.Result;
import com.example.student_innovation.service.TaskService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/task")
public class TaskController {
    @Resource
    private TaskService taskService;
    @GetMapping("/findById")
    public Result findById(Integer taskId){
        Task task=taskService.findById(taskId);
        return Result.success("成功",task);
    }

    /**
     * 下发任务，目标点为下单地点
     * @param task
     * @return
     */
    @PostMapping("/createTask")
    public Result createTask(@RequestBody Task task){
        Result result=taskService.createTask(task);
        return result;
    }

    /**
     * 获取任务状态
     * @param taskId
     * @return
     */
    @GetMapping("/getTaskStatus")
    public Result getTaskStatus(Integer taskId){
        Result result=taskService.getTaskStatus(taskId);
        return result;
    }

    /**
     * 用户已经把货物放在无人车上
     * @param taskId
     * @return
     */
    @GetMapping("/hasDeliver")
    public Result hasDelivery(Integer taskId){
        Result result=taskService.hasDelivery(taskId);
        return result;
    }

    /**
     * 用户已经确认收货
     * @param taskId
     * @return
     */
    @GetMapping("/hasReceive")
    public Result hasReceive(Integer taskId){
        Result result=taskService.hasReceive(taskId);
        return result;
    }
}
