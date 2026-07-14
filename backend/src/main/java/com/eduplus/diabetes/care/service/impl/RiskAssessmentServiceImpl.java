package com.eduplus.diabetes.care.service.impl;

import com.eduplus.diabetes.care.dto.request.RiskAssessmentRequest;
import com.eduplus.diabetes.care.entity.DiabetesRiskAssessment;
import com.eduplus.diabetes.care.mapper.DiabetesRiskAssessmentMapper;
import com.eduplus.diabetes.care.service.RiskAssessmentService;
import com.eduplus.diabetes.care.service.ai.RiskAssessmentAiService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * 风险评估 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class RiskAssessmentServiceImpl implements RiskAssessmentService {

    private final DiabetesRiskAssessmentMapper assessmentMapper;
    private final RiskAssessmentAiService riskAiService;

    @Override
    @Transactional
    public DiabetesRiskAssessment assess(Long userId, RiskAssessmentRequest request) {
        // 1. 调用 AI 进行风险评估
        String[] result = riskAiService.assessRisk(request);
        String riskLevel = result[0];
        String riskScoreStr = result[1];
        String aiSuggestion = result[2];

        // 2. 转换评估数据为 JSON
        String assessmentData = convertRequestToJson(request);

        // 3. 保存评估记录
        DiabetesRiskAssessment assessment = DiabetesRiskAssessment.builder()
                .userId(userId)
                .assessmentData(assessmentData)
                .riskLevel(riskLevel)
                .riskScore(new BigDecimal(riskScoreStr))
                .aiSuggestion(aiSuggestion)
                .build();

        assessmentMapper.insert(assessment);
        log.info("风险评估完成: userId={}, level={}, score={}", userId, riskLevel, riskScoreStr);

        return assessment;
    }

    @Override
    public List<DiabetesRiskAssessment> getHistory(Long userId) {
        return assessmentMapper.selectByUserId(userId, 20);
    }

    /**
     * 将请求参数转为 JSON 字符串
     */
    private String convertRequestToJson(RiskAssessmentRequest request) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.writeValueAsString(request);
        } catch (Exception e) {
            log.warn("转换评估请求 JSON 失败", e);
            return "{}";
        }
    }
}
