package com.eduplus.diabetes.care.service;

import com.eduplus.diabetes.care.dto.request.LoginRequest;
import com.eduplus.diabetes.care.dto.request.RegisterRequest;
import com.eduplus.diabetes.care.dto.response.LoginResponse;
import com.eduplus.diabetes.care.entity.User;

/**
 * 用户 Service 接口
 */
public interface UserService {

    /**
     * 用户注册
     */
    LoginResponse register(RegisterRequest request);

    /**
     * 用户登录
     */
    LoginResponse login(LoginRequest request);

    /**
     * 根据 ID 获取用户信息
     */
    User getUserById(Long id);

    /**
     * 更新用户信息
     */
    User updateUser(Long userId, User user);
}
