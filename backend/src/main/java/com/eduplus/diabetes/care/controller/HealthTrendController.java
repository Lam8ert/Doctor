package com.eduplus.diabetes.care.controller;

import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.Result;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.dto.response.HealthTrendResponse;
import com.eduplus.diabetes.care.service.HealthTrendService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 健康趋势 Controller（需登录）
 */
@Slf4j
@RestController
@RequestMapping("/api/health-trends")
@RequiredArgsConstructor
public class HealthTrendController {

    private final HealthTrendService healthTrendService;

    /**
     * 获取健康趋势数据
     * GET /api/health-trends?days=30
     */
    @GetMapping
    public Result<HealthTrendResponse> getTrends(
            HttpServletRequest request,
            @RequestParam(defaultValue = "30") int days) {
        Long userId = getRequiredUserId(request);
        HealthTrendResponse trends = healthTrendService.getHealthTrends(userId, days);
        return Result.success(trends);
    }

    private Long getRequiredUserId(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        return userId;
    }
}
