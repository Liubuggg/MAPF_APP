package com.example.student_innovation.service.implement;

import com.example.student_innovation.mapper.LocationMapper;
import com.example.student_innovation.pojo.Location;
import com.example.student_innovation.service.LocationService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocationServiceImplement implements LocationService {
    @Resource
    private LocationMapper locationMapper;

    @Override
    public List<Location> getByCode(String pickupLocation, String deliveryLocation) {
        List<Location>locationList=locationMapper.getByCode(pickupLocation,deliveryLocation);
        return locationList;
    }
}
