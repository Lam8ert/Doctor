package com.eduplus.diabetes.care.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 发送消息请求 DTO
 */
@Data
public class SendMessageRequest {

    @NotBlank(message = "消息内容不能为空")
    private String content;
}
