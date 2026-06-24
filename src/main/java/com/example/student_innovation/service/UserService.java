package com.example.student_innovation.service;

import com.example.student_innovation.result.Result;

public interface UserService {
    Result<String> login(String userName, String password);
}
