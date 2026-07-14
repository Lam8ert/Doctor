package com.eduplus.diabetes.care.mapper;

import com.eduplus.diabetes.care.entity.UserLifestyle;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户生活习惯 Mapper
 */
@Mapper
public interface UserLifestyleMapper {

    int insert(UserLifestyle lifestyle);

    UserLifestyle selectByUserId(Long userId);

    int updateByUserId(UserLifestyle lifestyle);
}
