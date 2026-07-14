package com.eduplus.diabetes.care.controller;

import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.Result;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.dto.response.PageResponse;
import com.eduplus.diabetes.care.service.FavoriteService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 收藏夹 Controller（需登录）
 */
@Slf4j
@RestController
@RequestMapping("/api/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    /**
     * 获取收藏列表
     * GET /api/favorites?page=1&size=10
     */
    @GetMapping
    public Result<PageResponse<Map<String, Object>>> listFavorites(
            HttpServletRequest request,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        Long userId = getRequiredUserId(request);
        PageResponse<Map<String, Object>> result = favoriteService.getFavorites(userId, page, size);
        return Result.success(result);
    }

    private Long getRequiredUserId(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        return userId;
    }
}
