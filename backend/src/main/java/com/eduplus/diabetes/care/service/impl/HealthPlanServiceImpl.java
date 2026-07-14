package com.eduplus.diabetes.care.service.impl;

import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.dto.response.PlanResponse;
import com.eduplus.diabetes.care.entity.HealthPlan;
import com.eduplus.diabetes.care.entity.User;
import com.eduplus.diabetes.care.entity.UserLifestyle;
import com.eduplus.diabetes.care.mapper.HealthPlanMapper;
import com.eduplus.diabetes.care.mapper.UserMapper;
import com.eduplus.diabetes.care.mapper.UserLifestyleMapper;
import com.eduplus.diabetes.care.service.HealthPlanService;
import com.eduplus.diabetes.care.service.ai.HealthPlanAiService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 健康方案 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class HealthPlanServiceImpl implements HealthPlanService {

    private final HealthPlanMapper planMapper;
    private final UserMapper userMapper;
    private final UserLifestyleMapper lifestyleMapper;
    private final HealthPlanAiService healthPlanAiService;

    @Override
    @Transactional
    public PlanResponse generatePlan(Long userId) {
        // 1. 获取用户信息
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }

        // 2. 获取生活习惯（可能没有）
        UserLifestyle lifestyle = lifestyleMapper.selectByUserId(userId);

        // 3. 将旧方案置为无效
        planMapper.deactivateByUserId(userId);

        // 4. 获取当前版本号
        HealthPlan oldPlan = planMapper.selectActiveByUserId(userId);
        int newVersion = (oldPlan != null) ? oldPlan.getVersion() + 1 : 1;

        // 5. AI 生成方案
        HealthPlan aiPlan = healthPlanAiService.generatePlan(user, lifestyle);

        // 6. 保存方案
        aiPlan.setIsActive(1);
        aiPlan.setVersion(newVersion);
        planMapper.insert(aiPlan);

        log.info("健康方案生成成功: userId={}, version={}", userId, newVersion);

        return PlanResponse.from(aiPlan);
    }

    @Override
    public PlanResponse getActivePlan(Long userId) {
        HealthPlan plan = planMapper.selectActiveByUserId(userId);
        if (plan == null) {
            throw new BusinessException(ResultCode.PLAN_NOT_FOUND);
        }
        return PlanResponse.from(plan);
    }
}
