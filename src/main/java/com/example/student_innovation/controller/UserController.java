package com.example.student_innovation.controller;

import com.example.student_innovation.result.Result;
import com.example.student_innovation.service.UserService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {
    @Resource
    private UserService userService;
    @PostMapping("/login")
    public Result<String> login(String account,String password){
        log.info("用户登录:账号：{} 密码:{}",account,password);
        Result<String>result=userService.login(account,password);
        return result;
    }
}
