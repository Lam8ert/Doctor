package com.eduplus.diabetes.care.controller;

import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.Result;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.dto.request.LifestyleRequest;
import com.eduplus.diabetes.care.entity.UserLifestyle;
import com.eduplus.diabetes.care.service.LifestyleService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 生活习惯 Controller（需登录）
 * 对应第二次信息录入
 */
@Slf4j
@RestController
@RequestMapping("/api/lifestyles")
@RequiredArgsConstructor
public class LifestyleController {

    private final LifestyleService lifestyleService;

    /**
     * 保存或更新生活习惯
     * PUT /api/lifestyles
     */
    @PutMapping
    public Result<UserLifestyle> saveOrUpdate(HttpServletRequest request,
                                               @Valid @RequestBody LifestyleRequest body) {
        Long userId = getRequiredUserId(request);
        UserLifestyle lifestyle = lifestyleService.saveOrUpdate(userId, body);
        return Result.success(lifestyle);
    }

    /**
     * 获取生活习惯
     * GET /api/lifestyles
     */
    @GetMapping
    public Result<UserLifestyle> getLifestyle(HttpServletRequest request) {
        Long userId = getRequiredUserId(request);
        UserLifestyle lifestyle = lifestyleService.getByUserId(userId);
        return Result.success(lifestyle);
    }

    private Long getRequiredUserId(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        return userId;
    }
}
