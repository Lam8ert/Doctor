package com.eduplus.diabetes.care.service.impl;

import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.dto.response.PageResponse;
import com.eduplus.diabetes.care.entity.HealthArticle;
import com.eduplus.diabetes.care.mapper.HealthArticleMapper;
import com.eduplus.diabetes.care.service.ArticleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 健康资讯 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {

    private final HealthArticleMapper articleMapper;

    @Override
    public PageResponse<HealthArticle> getPublishedArticles(int page, int size) {
        int offset = (page - 1) * size;
        List<HealthArticle> records = articleMapper.selectPublished(offset, size);
        long total = articleMapper.countPublished();
        return PageResponse.of(records, total, page, size);
    }

    @Override
    public HealthArticle getArticleById(Long id) {
        HealthArticle article = articleMapper.selectById(id);
        if (article == null) {
            throw new BusinessException(ResultCode.ARTICLE_NOT_FOUND);
        }
        return article;
    }

    @Override
    public PageResponse<HealthArticle> searchArticles(String keyword, int page, int size) {
        int offset = (page - 1) * size;
        List<HealthArticle> records = articleMapper.searchByKeyword(keyword, offset, size);
        long total = articleMapper.countSearchByKeyword(keyword);
        return PageResponse.of(records, total, page, size);
    }
}
