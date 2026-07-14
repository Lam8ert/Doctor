package com.eduplus.diabetes.care.service.impl;

import com.eduplus.diabetes.care.common.constant.CommonConstants;
import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.common.util.JwtUtil;
import com.eduplus.diabetes.care.common.util.PasswordEncoder;
import com.eduplus.diabetes.care.dto.request.LoginRequest;
import com.eduplus.diabetes.care.dto.request.RegisterRequest;
import com.eduplus.diabetes.care.dto.response.LoginResponse;
import com.eduplus.diabetes.care.entity.User;
import com.eduplus.diabetes.care.mapper.UserMapper;
import com.eduplus.diabetes.care.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    @Transactional
    public LoginResponse register(RegisterRequest request) {
        // 检查用户名是否已存在
        User existingUser = userMapper.selectByUsername(request.getUsername());
        if (existingUser != null) {
            throw new BusinessException(ResultCode.USERNAME_EXISTS);
        }

        // 创建新用户
        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .nickname(request.getNickname() != null ? request.getNickname() : request.getUsername())
                .phone(request.getPhone())
                .age(request.getAge())
                .height(request.getHeight())
                .weight(request.getWeight())
                .dietaryHabits(request.getDietaryHabits())
                .fastingBloodSugar(request.getFastingBloodSugar())
                .bloodPressureSystolic(request.getBloodPressureSystolic())
                .bloodPressureDiastolic(request.getBloodPressureDiastolic())
                .isActive(1)
                .build();

        userMapper.insert(user);

        // 生成 Token
        String token = jwtUtil.generateToken(user.getId(), user.getUsername());

        log.info("用户注册成功: userId={}, username={}", user.getId(), user.getUsername());

        return LoginResponse.builder()
                .token(token)
                .user(LoginResponse.UserInfo.from(user))
                .build();
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        // 查找用户
        User user = userMapper.selectByUsername(request.getUsername());
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }

        // 检查是否禁用
        if (user.getIsActive() != null && user.getIsActive() == 0) {
            throw new BusinessException(ResultCode.USER_DISABLED);
        }

        // 校验密码
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException(ResultCode.PASSWORD_ERROR);
        }

        // 生成 Token
        String token = jwtUtil.generateToken(user.getId(), user.getUsername());

        log.info("用户登录成功: userId={}, username={}", user.getId(), user.getUsername());

        return LoginResponse.builder()
                .token(token)
                .user(LoginResponse.UserInfo.from(user))
                .build();
    }

    @Override
    public User getUserById(Long id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }
        // 脱敏：不返回密码
        user.setPassword(null);
        return user;
    }

    @Override
    @Transactional
    public User updateUser(Long userId, User user) {
        User existingUser = userMapper.selectById(userId);
        if (existingUser == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }

        user.setId(userId);
        userMapper.updateById(user);

        return userMapper.selectById(userId);
    }
}
