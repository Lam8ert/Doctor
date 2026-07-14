package com.eduplus.diabetes.care.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 创建会话请求 DTO
 */
@Data
public class CreateSessionRequest {

    private Long doctorId;

    @NotBlank(message = "会话类型不能为空")
    private String sessionType; // doctor-医师咨询, assistant-AI助手

    private String sessionName;
}
