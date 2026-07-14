package com.eduplus.diabetes.care.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 用户生活习惯表（与用户一对一）
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserLifestyle {

    private Long id;
    private Long userId;
    private String sleepHabit;
    private String tastePreference;
    private String workType;
    private String workDescription;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
