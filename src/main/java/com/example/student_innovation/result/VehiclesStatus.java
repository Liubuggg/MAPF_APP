package com.example.student_innovation.result;

import lombok.Data;

import java.util.List;

@Data
public class VehiclesStatus {
    private List<String>box_status;
    private String run_status;
    private String task_type;
    private String target_id;
    private String target_point;
    private String target_map;
    private List<String> finished_path;
    private String now_point;
    private String next_point;
    private String mission_code;
    private String mission_id;
//    private String mission_details;
    private String mission_status;
    private String mechanical_failure_status;
    private String vx;
    private String vy;
    private String x;
    private String y;
    private String angle;
    private String confidence;
    private String obstacle;
    private String obstacle_onoff;
    private String online_status;
    private String emergency_button;
    private String map_name;
    private String floor;
    private String voltage;
    private String mah;
    private String power;
    private String electricity;
    private String bolt;

}
