package com.eduplus.diabetes.care.service;

import com.eduplus.diabetes.care.dto.response.PageResponse;
import com.eduplus.diabetes.care.entity.ArticleFavorite;
import java.util.Map;

/**
 * 文章收藏 Service 接口
 */
public interface FavoriteService {

    /**
     * 收藏文章
     */
    void favorite(Long userId, Long articleId);

    /**
     * 取消收藏
     */
    void unfavorite(Long userId, Long articleId);

    /**
     * 获取收藏列表
     */
    PageResponse<Map<String, Object>> getFavorites(Long userId, int page, int size);

    /**
     * 检查是否已收藏
     */
    boolean isFavorited(Long userId, Long articleId);
}
