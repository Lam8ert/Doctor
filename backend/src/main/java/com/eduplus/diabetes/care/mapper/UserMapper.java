package com.eduplus.diabetes.care.mapper;

import com.eduplus.diabetes.care.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 用户 Mapper
 */
@Mapper
public interface UserMapper {

    int insert(User user);

    User selectById(Long id);

    User selectByUsername(String username);

    int updateById(User user);

    int updatePassword(@Param("id") Long id, @Param("password") String password);
}
