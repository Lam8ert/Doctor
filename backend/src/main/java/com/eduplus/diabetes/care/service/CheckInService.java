package com.eduplus.diabetes.care.service;

import com.eduplus.diabetes.care.dto.request.CheckInRequest;
import com.eduplus.diabetes.care.entity.CheckInRecord;
import java.util.List;

/**
 * 打卡 Service 接口
 */
public interface CheckInService {

    /**
     * 提交今日打卡
     */
    CheckInRecord checkIn(Long userId, CheckInRequest request);

    /**
     * 获取今日打卡状态
     */
    CheckInRecord getTodayCheckIn(Long userId);

    /**
     * 获取打卡历史（按月）
     */
    List<CheckInRecord> getCheckInHistory(Long userId, Integer year, Integer month);

    /**
     * 获取打卡统计
     */
    long getCheckInCount(Long userId);
}
