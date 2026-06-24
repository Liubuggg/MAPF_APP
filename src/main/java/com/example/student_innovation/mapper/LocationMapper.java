package com.example.student_innovation.mapper;

import com.example.student_innovation.pojo.Location;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface LocationMapper {
    @Select("SELECT *FROM student_innovation.Locations WHERE location_code=#{pickupLocation} OR location_code=#{deliveryLocation}")
    List<Location> getByCode(String pickupLocation, String deliveryLocation);
}
