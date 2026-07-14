package com.eduplus.diabetes.care.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 健康资讯表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HealthArticle {

    private Long id;
    private String title;
    private String summary;
    private String coverImage;
    private String content;
    private String sourceUrl;
    private String sourceName;
    private String tags;
    private Integer status;
    private Integer isCrawled;
    private LocalDateTime publishedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
