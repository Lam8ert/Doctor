package com.eduplus.diabetes.care.controller;

import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.Result;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.dto.response.PageResponse;
import com.eduplus.diabetes.care.entity.HealthArticle;
import com.eduplus.diabetes.care.service.ArticleService;
import com.eduplus.diabetes.care.service.FavoriteService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 健康资讯 Controller
 * - 查看列表/详情：公开（无需登录）
 * - 收藏/取消收藏：需登录
 */
@Slf4j
@RestController
@RequestMapping("/api/articles")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;
    private final FavoriteService favoriteService;

    /**
     * 获取资讯分页列表（公开）
     * GET /api/articles?page=1&size=10&keyword=
     */
    @GetMapping
    public Result<PageResponse<HealthArticle>> listArticles(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword) {

        PageResponse<HealthArticle> result;
        if (keyword != null && !keyword.isBlank()) {
            result = articleService.searchArticles(keyword, page, size);
        } else {
            result = articleService.getPublishedArticles(page, size);
        }
        return Result.success(result);
    }

    /**
     * 获取资讯详情（公开）
     * GET /api/articles/{id}
     */
    @GetMapping("/{id}")
    public Result<HealthArticle> getArticle(@PathVariable Long id) {
        HealthArticle article = articleService.getArticleById(id);
        return Result.success(article);
    }

    /**
     * 收藏文章（需登录）
     * POST /api/articles/{id}/favorite
     */
    @PostMapping("/{id}/favorite")
    public Result<Void> favorite(HttpServletRequest request, @PathVariable Long id) {
        Long userId = getRequiredUserId(request);
        favoriteService.favorite(userId, id);
        return Result.success("收藏成功", null);
    }

    /**
     * 取消收藏（需登录）
     * DELETE /api/articles/{id}/favorite
     */
    @DeleteMapping("/{id}/favorite")
    public Result<Void> unfavorite(HttpServletRequest request, @PathVariable Long id) {
        Long userId = getRequiredUserId(request);
        favoriteService.unfavorite(userId, id);
        return Result.success("已取消收藏", null);
    }

    /**
     * 检查是否已收藏（需登录）
     * GET /api/articles/{id}/favorite/status
     */
    @GetMapping("/{id}/favorite/status")
    public Result<Boolean> checkFavorite(HttpServletRequest request, @PathVariable Long id) {
        Long userId = getRequiredUserId(request);
        boolean isFav = favoriteService.isFavorited(userId, id);
        return Result.success(isFav);
    }

    private Long getRequiredUserId(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        return userId;
    }
}
