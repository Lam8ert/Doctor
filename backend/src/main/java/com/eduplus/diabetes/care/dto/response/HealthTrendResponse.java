package com.eduplus.diabetes.care.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * 健康趋势响应 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HealthTrendResponse {

    /** 血糖趋势 */
    private List<Map<String, Object>> bloodSugarTrend;

    /** 打卡统计 */
    private CheckInStats checkInStats;

    /** 风险评估趋势 */
    private List<Map<String, Object>> riskTrend;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CheckInStats {
        private long monthlyCheckInCount;
        private long consecutiveCheckInDays;
        private String averageSleepDuration;
        private long totalCheckInCount;
    }
}
