package com.eduplus.diabetes.care.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 保存/更新生活习惯请求 DTO
 */
@Data
public class LifestyleRequest {

    @NotBlank(message = "作息习惯不能为空")
    private String sleepHabit;       // 早睡早起/晚睡早起/晚睡晚起

    @NotBlank(message = "口味偏好不能为空")
    private String tastePreference;  // 偏咸/偏甜/其他

    @NotBlank(message = "工作类型不能为空")
    private String workType;         // 脑力劳动者/体力劳动者/其他

    private String workDescription;  // 工作情况补充说明
}
