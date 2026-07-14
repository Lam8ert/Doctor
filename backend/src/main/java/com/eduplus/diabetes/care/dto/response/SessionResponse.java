package com.eduplus.diabetes.care.dto.response;

import com.eduplus.diabetes.care.entity.ChatMessage;
import com.eduplus.diabetes.care.entity.ChatSession;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 会话响应 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SessionResponse {

    private Long id;
    private Long userId;
    private Long doctorId;
    private String sessionName;
    private String sessionType;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static SessionResponse from(ChatSession session) {
        return SessionResponse.builder()
                .id(session.getId())
                .userId(session.getUserId())
                .doctorId(session.getDoctorId())
                .sessionName(session.getSessionName())
                .sessionType(session.getSessionType())
                .createdAt(session.getCreatedAt())
                .updatedAt(session.getUpdatedAt())
                .build();
    }

    /**
     * 消息响应 DTO
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MessageResponse {
        private Long id;
        private Long sessionId;
        private String role;
        private String content;
        private LocalDateTime createdAt;

        public static MessageResponse from(ChatMessage message) {
            return MessageResponse.builder()
                    .id(message.getId())
                    .sessionId(message.getSessionId())
                    .role(message.getRole())
                    .content(message.getContent())
                    .createdAt(message.getCreatedAt())
                    .build();
        }
    }
}
