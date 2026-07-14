package com.eduplus.diabetes.care.service.impl;

import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.dto.request.CheckInRequest;
import com.eduplus.diabetes.care.entity.CheckInRecord;
import com.eduplus.diabetes.care.mapper.CheckInRecordMapper;
import com.eduplus.diabetes.care.service.CheckInService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 打卡 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CheckInServiceImpl implements CheckInService {

    private final CheckInRecordMapper checkInMapper;

    @Override
    @Transactional
    public CheckInRecord checkIn(Long userId, CheckInRequest request) {
        LocalDate today = LocalDate.now();

        // 检查今日是否已打卡
        CheckInRecord existing = checkInMapper.selectByUserAndDate(userId, today);
        if (existing != null) {
            throw new BusinessException(ResultCode.DUPLICATE_CHECKIN);
        }

        // 创建打卡记录
        CheckInRecord record = CheckInRecord.builder()
                .userId(userId)
                .checkInDate(today)
                .mealsDescription(request.getMealsDescription())
                .exerciseDescription(request.getExerciseDescription())
                .sleepAt(parseTime(request.getSleepAt()))
                .wakeAt(parseTime(request.getWakeAt()))
                .build();

        checkInMapper.insert(record);
        log.info("打卡成功: userId={}, date={}", userId, today);
        return record;
    }

    @Override
    public CheckInRecord getTodayCheckIn(Long userId) {
        return checkInMapper.selectByUserAndDate(userId, LocalDate.now());
    }

    @Override
    public List<CheckInRecord> getCheckInHistory(Long userId, Integer year, Integer month) {
        LocalDate now = LocalDate.now();
        int y = (year != null) ? year : now.getYear();
        int m = (month != null) ? month : now.getMonthValue();

        LocalDate startDate = LocalDate.of(y, m, 1);
        LocalDate endDate = startDate.plusMonths(1).minusDays(1);

        return checkInMapper.selectByUserIdAndMonth(userId, startDate, endDate);
    }

    @Override
    public long getCheckInCount(Long userId) {
        return checkInMapper.countByUserId(userId);
    }

    private LocalTime parseTime(String timeStr) {
        if (timeStr == null || timeStr.isBlank()) return null;
        try {
            return LocalTime.parse(timeStr.trim(), DateTimeFormatter.ofPattern("HH:mm"));
        } catch (Exception e) {
            log.warn("时间格式解析失败: {}", timeStr);
            return null;
        }
    }
}
