package com.eduplus.diabetes.care.controller;

import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.Result;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.dto.request.CheckInRequest;
import com.eduplus.diabetes.care.entity.CheckInRecord;
import com.eduplus.diabetes.care.service.CheckInService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 打卡 Controller（需登录）
 */
@Slf4j
@RestController
@RequestMapping("/api/check-in")
@RequiredArgsConstructor
public class CheckInController {

    private final CheckInService checkInService;

    /**
     * 提交今日打卡
     * POST /api/check-in
     */
    @PostMapping
    public Result<CheckInRecord> checkIn(HttpServletRequest request,
                                          @Valid @RequestBody CheckInRequest body) {
        Long userId = getRequiredUserId(request);
        CheckInRecord record = checkInService.checkIn(userId, body);
        return Result.success(record);
    }

    /**
     * 获取今日打卡状态
     * GET /api/check-in/today
     */
    @GetMapping("/today")
    public Result<CheckInRecord> getToday(HttpServletRequest request) {
        Long userId = getRequiredUserId(request);
        CheckInRecord record = checkInService.getTodayCheckIn(userId);
        return Result.success(record);
    }

    /**
     * 获取打卡历史
     * GET /api/check-in/history?year=2026&month=7
     */
    @GetMapping("/history")
    public Result<List<CheckInRecord>> getHistory(
            HttpServletRequest request,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Integer month) {
        Long userId = getRequiredUserId(request);
        List<CheckInRecord> records = checkInService.getCheckInHistory(userId, year, month);
        return Result.success(records);
    }

    /**
     * 获取打卡统计
     * GET /api/check-in/stats
     */
    @GetMapping("/stats")
    public Result<Long> getStats(HttpServletRequest request) {
        Long userId = getRequiredUserId(request);
        long count = checkInService.getCheckInCount(userId);
        return Result.success(count);
    }

    private Long getRequiredUserId(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        return userId;
    }
}
