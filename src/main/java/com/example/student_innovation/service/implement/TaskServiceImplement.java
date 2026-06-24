package com.example.student_innovation.service.implement;

import com.example.student_innovation.mapper.AutonomousVehiclesMapper;
import com.example.student_innovation.mapper.TaskMapper;
import com.example.student_innovation.mapper.TaskStatusMapper;
import com.example.student_innovation.pojo.AutonomousVehicles;
import com.example.student_innovation.pojo.Task;
import com.example.student_innovation.pojo.TaskStatus;
import com.example.student_innovation.result.RequestBody;
import com.example.student_innovation.result.Result;
import com.example.student_innovation.result.VehiclesStatus;
import com.example.student_innovation.service.TaskService;
import com.example.student_innovation.utils.ThreadLocalUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class TaskServiceImplement implements TaskService {
    @Resource
    private TaskMapper taskMapper;
    @Resource
    private AutonomousVehiclesMapper autonomousVehiclesMapper;
    @Resource
    private RestTemplate restTemplate;
    @Resource
    private TaskStatusMapper taskStatusMapper;
    @Override
    public Task findById(Integer taskId) {
        return taskMapper.findById(taskId);
    }

    @Override
    @Transactional
    public Result createTask(Task task) {
        Map<String,Object>claim= ThreadLocalUtil.get();
        Integer creatorId= (Integer) claim.get("id");
        task.setCreateTime(LocalDateTime.now());
        task.setUpdateTime(LocalDateTime.now());
        task.setCreatorId(creatorId);
        task.setIsFinished(0);//未完成

        //寻找空闲车辆
        List<AutonomousVehicles> autonomousVehicles=autonomousVehiclesMapper.findProper();
        if(autonomousVehicles.isEmpty()){
            return Result.error("暂时没有空闲车辆，请稍后再试");
        }
        //找到车辆，任务表关联
        AutonomousVehicles  autonomousVehicles1= autonomousVehicles.get(0);
        task.setVehicleId(autonomousVehicles1.getId());

        taskMapper.insert(task);
        Integer taskId=task.getId();

        log.info("任务id{}",taskId);

        //设置任务状态表
        TaskStatus taskStatus=new TaskStatus();
        taskStatus.setTaskId(taskId);
        taskStatus.setCreateTime(LocalDateTime.now());
        taskStatus.setUpdateTime(LocalDateTime.now());
        taskStatus.setDirection(0);//来
        taskStatus.setTaskStatus(0);//正在执行

        log.info(taskStatus.toString());
        taskStatusMapper.insert(taskStatus);

        //修改车辆状态为使用1
        autonomousVehicles1.setUpdateTime(LocalDateTime.now());
        autonomousVehicles1.setUsageStatus(1);
        autonomousVehiclesMapper.update(autonomousVehicles1);



        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url="http://192.168.192.168:8080/api/v1/tasks/";
        String requestJson = String.format("""
    {
      "location": "%s",
      "mission_id": "%s"
    }""", task.getPickupLocation(), taskId);
        HttpEntity<String> entity = new HttpEntity<>(requestJson, headers);

        String response = restTemplate.postForObject(url, entity, String.class);
        log.info("响应内容：{}", response);
//        Result result= restTemplate.postForObject(url, entity, Result.class);
//        log.info("响应内容：{}",result);
        //发送请求
//        RequestBody requestBody=new RequestBody();
//        requestBody.setLocation(task.getPickupLocation());
//        requestBody.setMission_id(taskId.toString());
//        Result result = restTemplate.postForObject("http://" + autonomousVehicles1.getIpAddress() + "/api/v1/tasks", requestBody, Result.class);
//        if(result.getCode().equals("200"))
//        {
//            return Result.success("操作成功",task);
//        }
       return Result.error("操作失败");
    }

    @Transactional
    @Override
    public Result getTaskStatus(Integer taskId) {
        Task task=taskMapper.findById(taskId);
        if(task.getIsFinished()==1){
            return Result.success("订单已完成");
        }



        AutonomousVehicles autonomousVehicles=autonomousVehiclesMapper.findById(task.getVehicleId());
        String url ="http://"+autonomousVehicles.getIpAddress() + "/api/v1/status/?lost_time=1000&lost_measures=2&lost_location=" + task.getPickupLocation();
        ResponseEntity<String> responseEntity = restTemplate.getForEntity(url, String.class);
        log.info("Status Code:{} " , responseEntity.getStatusCodeValue());
        log.info("Response Body: {}" , responseEntity.getBody());
//        ResponseEntity<Result<VehiclesStatus>> responseEntity = restTemplate.exchange(
//                "http://"+autonomousVehicles.getIpAddress() + "/api/v1/status/?lost_time=1000&lost_measures=2&lost_location=" + task.getPickupLocation(),
//                HttpMethod.GET,
//                null,
//                new ParameterizedTypeReference<>() {
//                }
//        );
//        //无人车返回的状态信息
//        Result<VehiclesStatus> result = responseEntity.getBody();
//
//        //已经走过的路径
//        List<String>finished_path= result.getData().getFinished_path();
//
//        //得到订单状态列表
//        List<TaskStatus> taskStatusList=taskStatusMapper.findByTaskId(taskId);
//
//        TaskStatus taskStatus;
//        if(taskStatusList.size()==1){
//             taskStatus=taskStatusList.get(0);//选择来的
//        }else {
//            taskStatus=taskStatusList.get(1);//选择去的
//        }
//        //更新订单状态
//        taskStatus.setFinishedPath(String.join(",",finished_path));
//        taskStatus.setNowPoint(result.getData().getNow_point());
//        taskStatus.setUpdateTime(LocalDateTime.now());
//        if (result.getData().getMission_status().equals("2")){
//            taskStatus.setTaskStatus(1);
//            //可加一个邮箱或者短信通知功能
//        }
//
//        //更新车状态
//        autonomousVehicles.setMah(Integer.parseInt(result.getData().getMah()));
//        autonomousVehicles.setPower(Integer.parseInt(result.getData().getPower()));
//
//
//        autonomousVehiclesMapper.update(autonomousVehicles);
//        taskStatusMapper.update(taskStatus);
//        //更新后的数据
//        taskStatusList=taskStatusMapper.findByTaskId(taskId);

//        return Result.success("操作成功",taskStatusList);
        return Result.success("操作成功");
    }

    @Override
    @Transactional
    public Result hasDelivery(Integer taskId) {
        //创建去的订单状态
        TaskStatus taskStatus=new TaskStatus();
        taskStatus.setTaskId(taskId);
        taskStatus.setCreateTime(LocalDateTime.now());
        taskStatus.setUpdateTime(LocalDateTime.now());
        taskStatus.setTaskStatus(0);
       taskStatus.setDirection(1);//去的方向
        taskStatusMapper.insert(taskStatus);

        Task task=taskMapper.findById(taskId);


        //设置请求体内容
        RequestBody requestBody=new RequestBody();
        requestBody.setLocation(task.getDeliveryLocation());
        requestBody.setMission_id(taskId.toString());


        //得到无人车
        AutonomousVehicles autonomousVehicles=autonomousVehiclesMapper.findById(task.getVehicleId());
        //发生任务给无人车
        Result result=restTemplate.postForObject(autonomousVehicles.getIpAddress()+"/api/v1/tasks",requestBody,Result.class);
        if(result.getCode().equals("200")){
            return Result.success("操作成功",task);
        }
        return Result.error("操作失败");
    }

    @Transactional
    @Override
    public Result hasReceive(Integer taskId) {
        List<TaskStatus>taskStatusList=taskStatusMapper.findByTaskId(taskId);
        if(taskStatusList.size()==1||taskStatusList.get(1).getTaskStatus()==0){
            return Result.error("无人车还未到达");
        }//防止提前点收货
        Task task=taskMapper.findById(taskId);
        AutonomousVehicles autonomousVehicles=autonomousVehiclesMapper.findById(task.getVehicleId());
        autonomousVehicles.setUsageStatus(0);//把小车处于未使用状态

        task.setUpdateTime(LocalDateTime.now());
        task.setIsFinished(1);//设置状态为完成

        autonomousVehiclesMapper.update(autonomousVehicles);
        taskMapper.update(task);
        return Result.success("用户已收货",task);
    }
}
