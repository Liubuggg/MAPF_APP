package com.example.student_innovation.mapper;

import com.example.student_innovation.pojo.AutonomousVehicles;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface AutonomousVehiclesMapper {

    @Select("SELECT *FROM student_innovation.AutonomousVehicles WHERE online_status=1 AND usage_status=0 ")
    public List<AutonomousVehicles> findProper() ;

    @Update("UPDATE student_innovation.AutonomousVehicles SET mah=#{mah},power=#{power},usage_status=#{usageStatus},online_status=#{onlineStatus},update_time=#{updateTime} Where id=#{id}")
    void update(AutonomousVehicles autonomousVehicles1);

    @Select("SELECT *FROM student_innovation.AutonomousVehicles WHERE id=#{vehicleId}")
    AutonomousVehicles findById(Integer vehicleId);
}
