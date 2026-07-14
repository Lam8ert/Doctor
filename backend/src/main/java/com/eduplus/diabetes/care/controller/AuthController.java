package com.eduplus.diabetes.care.controller;

import com.eduplus.diabetes.care.common.result.Result;
import com.eduplus.diabetes.care.dto.request.LoginRequest;
import com.eduplus.diabetes.care.dto.request.RegisterRequest;
import com.eduplus.diabetes.care.dto.response.LoginResponse;
import com.eduplus.diabetes.care.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 认证 Controller - 注册 + 登录
 */
@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    /**
     * 用户登录
     * POST /api/auth/login
     */
    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = userService.login(request);
        return Result.success(response);
    }
}
