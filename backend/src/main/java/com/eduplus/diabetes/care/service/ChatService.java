package com.eduplus.diabetes.care.service;

import com.eduplus.diabetes.care.dto.request.CreateSessionRequest;
import com.eduplus.diabetes.care.dto.request.SendMessageRequest;
import com.eduplus.diabetes.care.dto.response.SessionResponse;
import com.eduplus.diabetes.care.dto.response.SessionResponse.MessageResponse;

import java.util.List;

/**
 * 对话 Service 接口
 */
public interface ChatService {

    /**
     * 创建新会话
     */
    SessionResponse createSession(Long userId, CreateSessionRequest request);

    /**
     * 获取用户的会话列表
     */
    List<SessionResponse> getUserSessions(Long userId, String sessionType);

    /**
     * 发送消息并获取 AI 回复
     */
    MessageResponse sendMessage(Long userId, Long sessionId, SendMessageRequest request);

    /**
     * 获取会话的历史消息
     */
    List<MessageResponse> getSessionMessages(Long userId, Long sessionId);
}
