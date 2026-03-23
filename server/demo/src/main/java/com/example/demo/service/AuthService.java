package com.example.demo.service;


import com.example.demo.request.LoginRequest;
import com.example.demo.request.RegisterRequest;
import com.example.demo.response.UserVO;
import java.util.Map;

public interface AuthService {

    Map<String, Object> login(LoginRequest request);
    void register(RegisterRequest request);
    void logout();
    UserVO getCurrentUser();
}
