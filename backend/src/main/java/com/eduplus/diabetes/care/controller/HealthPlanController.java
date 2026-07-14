package com.eduplus.diabetes.care.controller;

import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.Result;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.dto.response.PlanResponse;
import com.eduplus.diabetes.care.service.HealthPlanService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 健康方案 Controller（需登录）
 */
@Slf4j
@RestController
@RequestMapping("/api/plans")
@RequiredArgsConstructor
public class HealthPlanController {

    private final HealthPlanService healthPlanService;

    /**
     * AI 生成健康方案
     * POST /api/plans/generate
     */
    @PostMapping("/generate")
    public Result<PlanResponse> generatePlan(HttpServletRequest request) {
        Long userId = getRequiredUserId(request);
        PlanResponse plan = healthPlanService.generatePlan(userId);
        return Result.success(plan);
    }

    /**
     * 获取当前生效方案
     * GET /api/plans/active
     */
    @GetMapping("/active")
    public Result<PlanResponse> getActivePlan(HttpServletRequest request) {
        Long userId = getRequiredUserId(request);
        PlanResponse plan = healthPlanService.getActivePlan(userId);
        return Result.success(plan);
    }

    private Long getRequiredUserId(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        return userId;
    }
}
