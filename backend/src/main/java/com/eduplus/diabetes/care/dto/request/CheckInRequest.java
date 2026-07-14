package com.eduplus.diabetes.care.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalTime;

/**
 * 打卡请求 DTO
 */
@Data
public class CheckInRequest {

    @NotBlank(message = "饮食内容不能为空")
    private String mealsDescription;

    @NotBlank(message = "运动内容不能为空")
    private String exerciseDescription;

    private String sleepAt;   // 晚上就寝时间 HH:mm
    private String wakeAt;    // 早晨起床时间 HH:mm
}
