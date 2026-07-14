package com.eduplus.diabetes.care.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 聊天会话表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChatSession {

    private Long id;
    private Long userId;
    private Long doctorId;
    private String sessionName;
    private String sessionType;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
