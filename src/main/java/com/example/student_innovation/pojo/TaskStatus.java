package com.example.student_innovation.pojo;

import lombok.Data;

@Data
public class TaskStatus extends BaseEntity{
    private Integer taskId;
    private String finishedPath;//已经经过的站点
    private String nowPoint;//目前站点
    private Integer taskStatus;//任务状态： "0正在执行 1执行完成"
    private Integer direction;//任务方向：0来，1去
}
