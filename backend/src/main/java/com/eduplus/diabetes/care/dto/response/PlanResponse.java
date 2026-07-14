package com.eduplus.diabetes.care.dto.response;

import com.eduplus.diabetes.care.entity.HealthPlan;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 健康方案响应 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlanResponse {

    private Long id;
    private Long userId;
    private String dietPlan;
    private String exercisePlan;
    private String sleepPlan;
    private String aiAdvice;
    private Integer version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static PlanResponse from(HealthPlan plan) {
        return PlanResponse.builder()
                .id(plan.getId())
                .userId(plan.getUserId())
                .dietPlan(plan.getDietPlan())
                .exercisePlan(plan.getExercisePlan())
                .sleepPlan(plan.getSleepPlan())
                .aiAdvice(plan.getAiAdvice())
                .version(plan.getVersion())
                .createdAt(plan.getCreatedAt())
                .updatedAt(plan.getUpdatedAt())
                .build();
    }
}
