package com.example.student_innovation.controller;

import com.example.student_innovation.pojo.Location;
import com.example.student_innovation.result.Result;
import com.example.student_innovation.service.LocationService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/location")
public class LocationController {
    @Resource
    private LocationService locationService;
    @GetMapping("/getNameByCode")
    public Result<List<Location>>getNameByCode(String  pickupLocation, String deliveryLocation){
        List<Location>locationList=locationService.getByCode(pickupLocation,deliveryLocation);
        return Result.success("操作成功",locationList);
    }
}
