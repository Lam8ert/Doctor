package com.eduplus.diabetes.care.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * JWT 拦截器 - 验证 Token 并设置用户 ID 到请求属性
 * GET 请求可匿名访问，但 userId 为 null
 */
@Component
@RequiredArgsConstructor
public class JwtInterceptor implements HandlerInterceptor {

    private final com.eduplus.diabetes.care.common.util.JwtUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String authHeader = request.getHeader("Authorization");

        // 如果没有 Token，直接放行（匿名访问）
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            request.setAttribute("userId", null);
            return true;
        }

        String token = authHeader.substring(7);

        // Token 无效也放行（匿名）
        if (!jwtUtil.validateToken(token)) {
            request.setAttribute("userId", null);
            return true;
        }

        // 有效 Token，设置用户 ID
        Long userId = jwtUtil.getUserIdFromToken(token);
        request.setAttribute("userId", userId);
        return true;
    }
}
