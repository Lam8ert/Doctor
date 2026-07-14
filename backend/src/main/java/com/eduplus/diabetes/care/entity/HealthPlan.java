package com.eduplus.diabetes.care.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 健康生活方案表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HealthPlan {

    private Long id;
    private Long userId;
    private String dietPlan;
    private String exercisePlan;
    private String sleepPlan;
    private String aiAdvice;
    private Integer isActive;
    private Integer version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
