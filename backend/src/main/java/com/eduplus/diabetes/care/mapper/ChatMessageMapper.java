package com.eduplus.diabetes.care.mapper;

import com.eduplus.diabetes.care.entity.ChatMessage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 聊天消息 Mapper
 */
@Mapper
public interface ChatMessageMapper {

    int insert(ChatMessage message);

    List<ChatMessage> selectBySessionId(@Param("sessionId") Long sessionId,
                                        @Param("limit") Integer limit);
}
