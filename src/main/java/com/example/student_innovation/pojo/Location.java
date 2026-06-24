package com.example.student_innovation.pojo;

import lombok.Data;

@Data
public class Location extends BaseEntity{
    private String locationCode;//地点编号
    private String locationName;//地点名称
}
