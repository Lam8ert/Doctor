package com.eduplus.diabetes.care.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 用户表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    private Long id;
    private String username;
    private String password;
    private String nickname;
    private String avatar;
    private String phone;
    private Integer age;
    private BigDecimal height;
    private BigDecimal weight;
    private String dietaryHabits;
    private BigDecimal fastingBloodSugar;
    private Integer bloodPressureSystolic;
    private Integer bloodPressureDiastolic;
    private Integer isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
