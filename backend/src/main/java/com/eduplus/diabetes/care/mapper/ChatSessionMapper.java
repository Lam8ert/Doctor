package com.eduplus.diabetes.care.mapper;

import com.eduplus.diabetes.care.entity.ChatSession;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 聊天会话 Mapper
 */
@Mapper
public interface ChatSessionMapper {

    int insert(ChatSession session);

    ChatSession selectById(Long id);

    List<ChatSession> selectByUserId(@Param("userId") Long userId,
                                     @Param("sessionType") String sessionType);

    int updateById(ChatSession session);
}
