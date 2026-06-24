package com.example.student_innovation.service.implement;

import com.example.student_innovation.mapper.UserMapper;
import com.example.student_innovation.pojo.User;
import com.example.student_innovation.result.Result;
import com.example.student_innovation.service.UserService;
import com.example.student_innovation.utils.JwtUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.HashMap;
import java.util.Map;
@Slf4j
@Service
public class UserServiceImplement implements UserService {
    @Resource
    private UserMapper userMapper;
    @Override
    public Result<String> login(String account, String password) {
        User user=userMapper.findByAccount(account);
        if(user==null){
            return Result.error("用户不存在");
        }else {
            if(DigestUtils.md5DigestAsHex(password.getBytes()).equals(user.getPassword())){
                Map<String,Object> claims=new HashMap<>();
                claims.put("id",user.getId());
                claims.put("userName",user.getUserName());
                String token= JwtUtil.genToken(claims);
                return Result.success("登录成功",token);
            }else {
                return Result.error("密码错误");
            }
        }

    }
}
