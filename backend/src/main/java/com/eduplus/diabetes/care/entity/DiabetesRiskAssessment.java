package com.eduplus.diabetes.care.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 糖尿病风险评估表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DiabetesRiskAssessment {

    private Long id;
    private Long userId;
    private String assessmentData;
    private String riskLevel;
    private BigDecimal riskScore;
    private String aiSuggestion;
    private LocalDateTime createdAt;
}
