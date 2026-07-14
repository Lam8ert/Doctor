package com.eduplus.diabetes.care.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * 打卡记录表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckInRecord {

    private Long id;
    private Long userId;
    private LocalDate checkInDate;
    private String mealsDescription;
    private String exerciseDescription;
    private LocalTime sleepAt;
    private LocalTime wakeAt;
    private LocalDateTime createdAt;
}
