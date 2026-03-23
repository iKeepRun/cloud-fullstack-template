package com.example.demo.controller;

import com.example.common.GlobalResult;
import com.example.demo.request.LoginRequest;
import com.example.demo.request.RegisterRequest;
import com.example.demo.response.UserVO;
import com.example.demo.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "认证管理")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "用户登录")
    public GlobalResult<Map<String, Object>> login(@Valid @RequestBody LoginRequest request) {
        return GlobalResult.success(authService.login(request));
    }

    @PostMapping("/register")
    @Operation(summary = "用户注册")
    public GlobalResult<Void> register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);
        return GlobalResult.success();
    }

    @PostMapping("/logout")
    @Operation(summary = "用户登出")
    public GlobalResult<Void> logout() {
        authService.logout();
        return GlobalResult.success();
    }

    @GetMapping("/current")
    @Operation(summary = "获取当前用户")
    public GlobalResult<UserVO> getCurrentUser() {
        return GlobalResult.success(authService.getCurrentUser());
    }
}
