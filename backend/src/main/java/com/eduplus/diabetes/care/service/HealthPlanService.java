package com.eduplus.diabetes.care.service;

import com.eduplus.diabetes.care.dto.response.PlanResponse;

/**
 * 健康方案 Service 接口
 */
public interface HealthPlanService {

    /**
     * AI 生成健康方案
     */
    PlanResponse generatePlan(Long userId);

    /**
     * 获取当前生效的方案
     */
    PlanResponse getActivePlan(Long userId);
}
