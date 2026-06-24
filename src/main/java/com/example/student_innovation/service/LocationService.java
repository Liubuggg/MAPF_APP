package com.example.student_innovation.service;

import com.example.student_innovation.pojo.Location;

import java.util.List;

public interface LocationService {
    List<Location> getByCode(String pickupLocation, String deliveryLocation);
}
