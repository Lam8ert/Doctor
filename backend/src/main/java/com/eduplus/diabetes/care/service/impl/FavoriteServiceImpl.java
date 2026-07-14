package com.eduplus.diabetes.care.service.impl;

import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.dto.response.PageResponse;
import com.eduplus.diabetes.care.entity.ArticleFavorite;
import com.eduplus.diabetes.care.mapper.ArticleFavoriteMapper;
import com.eduplus.diabetes.care.mapper.HealthArticleMapper;
import com.eduplus.diabetes.care.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 文章收藏 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FavoriteServiceImpl implements FavoriteService {

    private final ArticleFavoriteMapper favoriteMapper;
    private final HealthArticleMapper articleMapper;

    @Override
    @Transactional
    public void favorite(Long userId, Long articleId) {
        // 检查文章是否存在
        if (articleMapper.selectById(articleId) == null) {
            throw new BusinessException(ResultCode.ARTICLE_NOT_FOUND);
        }

        // 检查是否已收藏
        ArticleFavorite existing = favoriteMapper.selectByUserAndArticle(userId, articleId);
        if (existing != null) {
            throw new BusinessException(ResultCode.FAVORITE_EXISTS);
        }

        ArticleFavorite favorite = ArticleFavorite.builder()
                .userId(userId)
                .articleId(articleId)
                .build();
        favoriteMapper.insert(favorite);
        log.info("文章收藏成功: userId={}, articleId={}", userId, articleId);
    }

    @Override
    @Transactional
    public void unfavorite(Long userId, Long articleId) {
        ArticleFavorite existing = favoriteMapper.selectByUserAndArticle(userId, articleId);
        if (existing == null) {
            throw new BusinessException(ResultCode.FAVORITE_NOT_FOUND);
        }
        favoriteMapper.delete(userId, articleId);
        log.info("取消收藏成功: userId={}, articleId={}", userId, articleId);
    }

    @Override
    public PageResponse<Map<String, Object>> getFavorites(Long userId, int page, int size) {
        int offset = (page - 1) * size;
        List<ArticleFavorite> favorites = favoriteMapper.selectByUserId(userId, offset, size);
        long total = favoriteMapper.countByUserId(userId);

        List<Map<String, Object>> records = new ArrayList<>();
        for (ArticleFavorite fav : favorites) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("id", fav.getId());
            item.put("articleId", fav.getArticleId());
            item.put("createdAt", fav.getCreatedAt());
            records.add(item);
        }

        return PageResponse.of(records, total, page, size);
    }

    @Override
    public boolean isFavorited(Long userId, Long articleId) {
        return favoriteMapper.selectByUserAndArticle(userId, articleId) != null;
    }
}
