package com.eduplus.diabetes.care.mapper;

import com.eduplus.diabetes.care.entity.ArticleFavorite;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 文章收藏 Mapper
 */
@Mapper
public interface ArticleFavoriteMapper {

    int insert(ArticleFavorite favorite);

    int delete(@Param("userId") Long userId, @Param("articleId") Long articleId);

    ArticleFavorite selectByUserAndArticle(@Param("userId") Long userId,
                                          @Param("articleId") Long articleId);

    List<java.util.Map<String, Object>> selectByUserId(@Param("userId") Long userId,
                                                       @Param("offset") int offset,
                                                       @Param("limit") int limit);

    long countByUserId(Long userId);
}
