package com.example.student_innovation.pojo;

import lombok.Data;
import org.springframework.util.DigestUtils;


@Data
public class User extends BaseEntity{
    private String userName;//用户名
    private String password;//密码
    private String contact;//联系方式
    private String email;//邮件
    private String role;//角色：教师，学生，管理员，其他

//    public void setPassword(String password) {
//        this.password = DigestUtils.md5DigestAsHex(password.getBytes());
//    }
}
