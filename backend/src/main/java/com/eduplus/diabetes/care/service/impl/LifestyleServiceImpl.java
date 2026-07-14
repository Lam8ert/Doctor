package com.eduplus.diabetes.care.service.impl;

import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.dto.request.LifestyleRequest;
import com.eduplus.diabetes.care.entity.UserLifestyle;
import com.eduplus.diabetes.care.mapper.UserLifestyleMapper;
import com.eduplus.diabetes.care.service.LifestyleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 生活习惯 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class LifestyleServiceImpl implements LifestyleService {

    private final UserLifestyleMapper lifestyleMapper;

    @Override
    @Transactional
    public UserLifestyle saveOrUpdate(Long userId, LifestyleRequest request) {
        UserLifestyle existing = lifestyleMapper.selectByUserId(userId);

        if (existing != null) {
            // 更新已有记录
            existing.setSleepHabit(request.getSleepHabit());
            existing.setTastePreference(request.getTastePreference());
            existing.setWorkType(request.getWorkType());
            existing.setWorkDescription(request.getWorkDescription());
            lifestyleMapper.updateByUserId(existing);
            log.info("生活习惯已更新: userId={}", userId);
            return lifestyleMapper.selectByUserId(userId);
        } else {
            // 新建记录
            UserLifestyle lifestyle = UserLifestyle.builder()
                    .userId(userId)
                    .sleepHabit(request.getSleepHabit())
                    .tastePreference(request.getTastePreference())
                    .workType(request.getWorkType())
                    .workDescription(request.getWorkDescription())
                    .build();
            lifestyleMapper.insert(lifestyle);
            log.info("生活习惯已创建: userId={}", userId);
            return lifestyle;
        }
    }

    @Override
    public UserLifestyle getByUserId(Long userId) {
        UserLifestyle lifestyle = lifestyleMapper.selectByUserId(userId);
        if (lifestyle == null) {
            throw new BusinessException(ResultCode.LIFESTYLE_NOT_FOUND);
        }
        return lifestyle;
    }
}
