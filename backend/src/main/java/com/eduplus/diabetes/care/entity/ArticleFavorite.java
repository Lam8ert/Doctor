package com.eduplus.diabetes.care.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 文章收藏表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArticleFavorite {

    private Long id;
    private Long userId;
    private Long articleId;
    private LocalDateTime createdAt;
}
