package com.eduplus.diabetes.care.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 风险评估请求 DTO
 */
@Data
public class RiskAssessmentRequest {

    @NotNull(message = "年龄不能为空")
    private Integer age;

    @NotNull(message = "身高不能为空")
    private BigDecimal height;

    @NotNull(message = "体重不能为空")
    private BigDecimal weight;

    @NotNull(message = "空腹血糖不能为空")
    private BigDecimal fastingBloodSugar;

    private Integer bloodPressureSystolic;
    private Integer bloodPressureDiastolic;
}
