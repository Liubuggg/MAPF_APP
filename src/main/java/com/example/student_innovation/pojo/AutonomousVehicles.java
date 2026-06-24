package com.example.student_innovation.pojo;

import lombok.Data;

@Data
public class AutonomousVehicles extends BaseEntity{
    private String vehicleName;//无人车名称
    private String ipAddress;//无人车ip地址
    private Integer mah;//电量：毫安时
    private Integer power;//电量百分比 0~100
    private Integer onlineStatus;//在线状态：0离线 1在线
    private Integer usageStatus;//使用状态：0未使用 1使用
}
