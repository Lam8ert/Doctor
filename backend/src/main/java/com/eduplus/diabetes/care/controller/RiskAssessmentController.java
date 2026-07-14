package com.eduplus.diabetes.care.controller;

import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.Result;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.dto.request.RiskAssessmentRequest;
import com.eduplus.diabetes.care.entity.DiabetesRiskAssessment;
import com.eduplus.diabetes.care.service.RiskAssessmentService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 风险评估 Controller（需登录）
 */
@Slf4j
@RestController
@RequestMapping("/api/risk")
@RequiredArgsConstructor
public class RiskAssessmentController {

    private final RiskAssessmentService riskAssessmentService;

    /**
     * 提交风险评估
     * POST /api/risk/assess
     */
    @PostMapping("/assess")
    public Result<DiabetesRiskAssessment> assess(HttpServletRequest request,
                                                  @Valid @RequestBody RiskAssessmentRequest body) {
        Long userId = getRequiredUserId(request);
        DiabetesRiskAssessment assessment = riskAssessmentService.assess(userId, body);
        return Result.success(assessment);
    }

    /**
     * 获取评估历史
     * GET /api/risk/history
     */
    @GetMapping("/history")
    public Result<List<DiabetesRiskAssessment>> getHistory(HttpServletRequest request) {
        Long userId = getRequiredUserId(request);
        List<DiabetesRiskAssessment> history = riskAssessmentService.getHistory(userId);
        return Result.success(history);
    }

    private Long getRequiredUserId(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        return userId;
    }
}
