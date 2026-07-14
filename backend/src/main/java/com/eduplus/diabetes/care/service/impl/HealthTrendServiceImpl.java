package com.eduplus.diabetes.care.service.impl;

import com.eduplus.diabetes.care.dto.response.HealthTrendResponse;
import com.eduplus.diabetes.care.entity.CheckInRecord;
import com.eduplus.diabetes.care.entity.DiabetesRiskAssessment;
import com.eduplus.diabetes.care.mapper.CheckInRecordMapper;
import com.eduplus.diabetes.care.mapper.DiabetesRiskAssessmentMapper;
import com.eduplus.diabetes.care.service.HealthTrendService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 健康趋势 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class HealthTrendServiceImpl implements HealthTrendService {

    private final CheckInRecordMapper checkInMapper;
    private final DiabetesRiskAssessmentMapper riskMapper;

    @Override
    public HealthTrendResponse getHealthTrends(Long userId, int days) {
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusDays(days - 1);

        // 1. 获取打卡记录
        List<CheckInRecord> checkIns = checkInMapper.selectByUserIdAndMonth(
                userId, startDate, endDate);

        // 2. 血糖趋势（从打卡记录中提取血糖数据，暂无血糖字段，展示打卡趋势）
        List<Map<String, Object>> bloodSugarTrend = buildCheckInTrend(checkIns, startDate, endDate);

        // 3. 打卡统计
        HealthTrendResponse.CheckInStats stats = buildCheckInStats(userId, checkIns);

        // 4. 风险评估趋势
        List<DiabetesRiskAssessment> risks = riskMapper.selectByUserId(userId, 10);
        List<Map<String, Object>> riskTrend = buildRiskTrend(risks);

        return HealthTrendResponse.builder()
                .bloodSugarTrend(bloodSugarTrend)
                .checkInStats(stats)
                .riskTrend(riskTrend)
                .build();
    }

    /**
     * 构建打卡趋势数据
     */
    private List<Map<String, Object>> buildCheckInTrend(List<CheckInRecord> checkIns,
                                                         LocalDate startDate, LocalDate endDate) {
        Set<LocalDate> checkInDates = checkIns.stream()
                .map(CheckInRecord::getCheckInDate)
                .collect(Collectors.toSet());

        List<Map<String, Object>> trend = new ArrayList<>();
        LocalDate date = startDate;
        while (!date.isAfter(endDate)) {
            Map<String, Object> point = new LinkedHashMap<>();
            point.put("date", date.toString());
            point.put("hasCheckIn", checkInDates.contains(date));
            trend.add(point);
            date = date.plusDays(1);
        }
        return trend;
    }

    /**
     * 构建打卡统计
     */
    private HealthTrendResponse.CheckInStats buildCheckInStats(Long userId,
                                                                List<CheckInRecord> checkIns) {
        LocalDate today = LocalDate.now();
        LocalDate monthStart = today.withDayOfMonth(1);

        // 本月打卡天数
        long monthlyCount = checkIns.stream()
                .filter(r -> !r.getCheckInDate().isBefore(monthStart))
                .count();

        // 连续打卡天数
        int consecutive = 0;
        LocalDate date = today;
        while (true) {
            LocalDate d = date;
            boolean hasCheckIn = checkIns.stream()
                    .anyMatch(r -> r.getCheckInDate().equals(d));
            if (!hasCheckIn) break;
            consecutive++;
            date = date.minusDays(1);
        }

        // 平均睡眠时长
        String avgSleep = calculateAverageSleep(checkIns);

        // 总打卡数
        long total = checkInMapper.countByUserId(userId);

        return HealthTrendResponse.CheckInStats.builder()
                .monthlyCheckInCount(monthlyCount)
                .consecutiveCheckInDays(consecutive)
                .averageSleepDuration(avgSleep)
                .totalCheckInCount(total)
                .build();
    }

    /**
     * 计算平均睡眠时长
     */
    private String calculateAverageSleep(List<CheckInRecord> checkIns) {
        List<CheckInRecord> withSleep = checkIns.stream()
                .filter(r -> r.getSleepAt() != null && r.getWakeAt() != null)
                .toList();

        if (withSleep.isEmpty()) return "暂无数据";

        long totalMinutes = 0;
        for (CheckInRecord r : withSleep) {
            LocalTime wake = r.getWakeAt();
            LocalTime sleep = r.getSleepAt();
            // 如果 wake < sleep，说明跨天
            long minutes;
            if (wake.isBefore(sleep)) {
                minutes = Duration.between(sleep, wake.plusHours(24)).toMinutes();
            } else {
                minutes = Duration.between(sleep, wake).toMinutes();
            }
            totalMinutes += minutes;
        }

        long avgMinutes = totalMinutes / withSleep.size();
        long hours = avgMinutes / 60;
        long mins = avgMinutes % 60;
        return hours + "h" + (mins > 0 ? mins + "min" : "");
    }

    /**
     * 构建风险趋势
     */
    private List<Map<String, Object>> buildRiskTrend(List<DiabetesRiskAssessment> risks) {
        return risks.stream().map(r -> {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("id", r.getId());
            item.put("riskLevel", r.getRiskLevel());
            item.put("riskScore", r.getRiskScore());
            item.put("createdAt", r.getCreatedAt());
            return item;
        }).collect(Collectors.toList());
    }
}
