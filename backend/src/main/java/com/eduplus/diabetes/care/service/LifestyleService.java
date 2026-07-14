package com.eduplus.diabetes.care.service;

import com.eduplus.diabetes.care.dto.request.LifestyleRequest;
import com.eduplus.diabetes.care.entity.UserLifestyle;

/**
 * 生活习惯 Service 接口
 */
public interface LifestyleService {

    /**
     * 保存或更新生活习惯（第二次信息录入）
     */
    UserLifestyle saveOrUpdate(Long userId, LifestyleRequest request);

    /**
     * 获取用户的生活习惯
     */
    UserLifestyle getByUserId(Long userId);
}
