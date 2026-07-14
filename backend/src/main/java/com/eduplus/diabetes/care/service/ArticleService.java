package com.eduplus.diabetes.care.service;

import com.eduplus.diabetes.care.dto.response.PageResponse;
import com.eduplus.diabetes.care.entity.HealthArticle;

/**
 * 健康资讯 Service 接口
 */
public interface ArticleService {

    /**
     * 分页查询已发布的资讯列表
     */
    PageResponse<HealthArticle> getPublishedArticles(int page, int size);

    /**
     * 根据 ID 获取资讯详情
     */
    HealthArticle getArticleById(Long id);

    /**
     * 搜索资讯
     */
    PageResponse<HealthArticle> searchArticles(String keyword, int page, int size);
}
