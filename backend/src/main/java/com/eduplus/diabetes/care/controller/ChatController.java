package com.eduplus.diabetes.care.controller;

import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.Result;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.dto.request.CreateSessionRequest;
import com.eduplus.diabetes.care.dto.request.SendMessageRequest;
import com.eduplus.diabetes.care.dto.response.SessionResponse;
import com.eduplus.diabetes.care.service.ChatService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 聊天对话 Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/sessions")
    public Result<SessionResponse> createSession(HttpServletRequest request,
                                                  @Valid @RequestBody CreateSessionRequest body) {
        Long userId = getRequiredUserId(request);
        SessionResponse session = chatService.createSession(userId, body);
        return Result.success(session);
    }

    @GetMapping("/sessions")
    public Result<List<SessionResponse>> listSessions(HttpServletRequest request,
                                                       @RequestParam(required = false) String type) {
        Long userId = getRequiredUserId(request);
        List<SessionResponse> sessions = chatService.getUserSessions(userId, type);
        return Result.success(sessions);
    }

    @GetMapping("/sessions/{sessionId}/messages")
    public Result<List<SessionResponse.MessageResponse>> getMessages(
            HttpServletRequest request, @PathVariable Long sessionId) {
        Long userId = getRequiredUserId(request);
        List<SessionResponse.MessageResponse> messages = chatService.getSessionMessages(userId, sessionId);
        return Result.success(messages);
    }

    @PostMapping("/sessions/{sessionId}/messages")
    public Result<SessionResponse.MessageResponse> sendMessage(
            HttpServletRequest request,
            @PathVariable Long sessionId,
            @Valid @RequestBody SendMessageRequest body) {
        Long userId = getRequiredUserId(request);
        SessionResponse.MessageResponse reply = chatService.sendMessage(userId, sessionId, body);
        return Result.success(reply);
    }

    private Long getRequiredUserId(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        return userId;
    }
}
