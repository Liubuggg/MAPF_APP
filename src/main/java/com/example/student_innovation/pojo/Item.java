package com.example.student_innovation.pojo;

import lombok.Data;

@Data
public class Item extends BaseEntity{
    private String itemName;//物品名称
    private String itemCode;//物品编号
}
