package com.eduplus.diabetes.care.mapper;

import com.eduplus.diabetes.care.entity.HealthArticle;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 健康资讯 Mapper
 */
@Mapper
public interface HealthArticleMapper {

    int insert(HealthArticle article);

    HealthArticle selectById(Long id);

    List<HealthArticle> selectPublished(@Param("offset") int offset,
                                        @Param("limit") int limit);

    long countPublished();

    List<HealthArticle> searchByKeyword(@Param("keyword") String keyword,
                                        @Param("offset") int offset,
                                        @Param("limit") int limit);

    long countSearchByKeyword(@Param("keyword") String keyword);
}
