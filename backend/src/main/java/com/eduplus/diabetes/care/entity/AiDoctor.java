package com.eduplus.diabetes.care.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * AI 医师表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AiDoctor {

    private Long id;
    private String name;
    private String title;
    private String specialty;
    private String introduction;
    private String avatar;
    private String personality;
    private Integer sortOrder;
    private Integer isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
