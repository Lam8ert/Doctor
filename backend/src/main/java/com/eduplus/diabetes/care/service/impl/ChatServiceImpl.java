package com.eduplus.diabetes.care.service.impl;

import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.dto.request.CreateSessionRequest;
import com.eduplus.diabetes.care.dto.request.SendMessageRequest;
import com.eduplus.diabetes.care.dto.response.SessionResponse;
import com.eduplus.diabetes.care.dto.response.SessionResponse.MessageResponse;
import com.eduplus.diabetes.care.entity.ChatMessage;
import com.eduplus.diabetes.care.entity.ChatSession;
import com.eduplus.diabetes.care.mapper.ChatMessageMapper;
import com.eduplus.diabetes.care.mapper.ChatSessionMapper;
import com.eduplus.diabetes.care.service.ChatService;
import com.eduplus.diabetes.care.service.ai.DeepSeekService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 对话 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final ChatSessionMapper sessionMapper;
    private final ChatMessageMapper messageMapper;
    private final DeepSeekService deepSeekService;

    @Override
    @Transactional
    public SessionResponse createSession(Long userId, CreateSessionRequest request) {
        String sessionName = request.getSessionName();
        if (sessionName == null || sessionName.isBlank()) {
            sessionName = "doctor".equals(request.getSessionType()) ? "医师咨询" : "AI 助手对话";
        }

        ChatSession session = ChatSession.builder()
                .userId(userId)
                .doctorId(request.getDoctorId())
                .sessionName(sessionName)
                .sessionType(request.getSessionType())
                .build();

        sessionMapper.insert(session);
        log.info("创建会话成功: sessionId={}, userId={}, type={}", session.getId(), userId, request.getSessionType());

        return SessionResponse.from(session);
    }

    @Override
    public List<SessionResponse> getUserSessions(Long userId, String sessionType) {
        List<ChatSession> sessions = sessionMapper.selectByUserId(userId, sessionType);
        return sessions.stream()
                .map(SessionResponse::from)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public MessageResponse sendMessage(Long userId, Long sessionId, SendMessageRequest request) {
        // 1. 校验会话是否存在且属于当前用户
        ChatSession session = sessionMapper.selectById(sessionId);
        if (session == null) {
            throw new BusinessException(ResultCode.SESSION_NOT_FOUND);
        }
        if (!session.getUserId().equals(userId)) {
            throw new BusinessException(ResultCode.FORBIDDEN);
        }

        // 2. 保存用户消息
        ChatMessage userMsg = ChatMessage.builder()
                .sessionId(sessionId)
                .userId(userId)
                .role("user")
                .content(request.getContent())
                .build();
        messageMapper.insert(userMsg);
        log.debug("用户消息已保存: sessionId={}, msgId={}", sessionId, userMsg.getId());

        // 3. 获取历史消息
        List<ChatMessage> history = messageMapper.selectBySessionId(sessionId, 20);
        List<String[]> historyMessages = new ArrayList<>();
        for (ChatMessage msg : history) {
            historyMessages.add(new String[]{msg.getRole(), msg.getContent()});
        }

        // 4. 调用 DeepSeek
        String aiReply = deepSeekService.chat(session.getDoctorId(), historyMessages, request.getContent());

        // 5. 保存 AI 回复
        ChatMessage aiMsg = ChatMessage.builder()
                .sessionId(sessionId)
                .userId(userId)
                .role("assistant")
                .content(aiReply)
                .build();
        messageMapper.insert(aiMsg);
        log.debug("AI 回复已保存: sessionId={}, msgId={}", sessionId, aiMsg.getId());

        return MessageResponse.from(aiMsg);
    }

    @Override
    public List<MessageResponse> getSessionMessages(Long userId, Long sessionId) {
        // 校验会话是否存在且属于当前用户
        ChatSession session = sessionMapper.selectById(sessionId);
        if (session == null) {
            throw new BusinessException(ResultCode.SESSION_NOT_FOUND);
        }
        if (!session.getUserId().equals(userId)) {
            throw new BusinessException(ResultCode.FORBIDDEN);
        }

        List<ChatMessage> messages = messageMapper.selectBySessionId(sessionId, null);
        return messages.stream()
                .map(MessageResponse::from)
                .collect(Collectors.toList());
    }
}
