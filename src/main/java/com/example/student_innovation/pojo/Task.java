package com.example.student_innovation.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Task extends BaseEntity{
    private Integer creatorId;//订单创建者id
    private Integer itemId;//物品id
    private Integer vehicleId;//无人车id
    private String senderName;//发件人姓名
    private String senderContact;//发件人联系电话
    private String pickupLocation;//发件人地址编号
    private String receiverName;//收件人姓名
    private String receiverContact;//收件人联系电话
    private String deliveryLocation;//收件人地址编号
    private Double weight;//物品重量
    private Integer isFinished;//是否完成：0未完成，1已完成
}
