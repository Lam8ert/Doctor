package com.eduplus.diabetes.care.service;

import com.eduplus.diabetes.care.dto.response.HealthTrendResponse;

/**
 * 健康趋势 Service 接口
 */
public interface HealthTrendService {

    /**
     * 获取用户健康趋势数据
     */
    HealthTrendResponse getHealthTrends(Long userId, int days);
}
