package com.eduplus.diabetes.care.service;

import com.eduplus.diabetes.care.dto.request.RiskAssessmentRequest;
import com.eduplus.diabetes.care.entity.DiabetesRiskAssessment;
import java.util.List;

/**
 * 风险评估 Service 接口
 */
public interface RiskAssessmentService {

    /**
     * 提交风险评估
     */
    DiabetesRiskAssessment assess(Long userId, RiskAssessmentRequest request);

    /**
     * 获取评估历史
     */
    List<DiabetesRiskAssessment> getHistory(Long userId);
}
