package com.eduplus.diabetes.care.service.impl;

import com.eduplus.diabetes.care.common.exception.BusinessException;
import com.eduplus.diabetes.care.common.result.ResultCode;
import com.eduplus.diabetes.care.entity.AiDoctor;
import com.eduplus.diabetes.care.mapper.AiDoctorMapper;
import com.eduplus.diabetes.care.service.DoctorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * AI 医师 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final AiDoctorMapper aiDoctorMapper;

    @Override
    public List<AiDoctor> getActiveDoctors() {
        return aiDoctorMapper.selectActiveDoctors();
    }

    @Override
    public AiDoctor getDoctorById(Long id) {
        AiDoctor doctor = aiDoctorMapper.selectById(id);
        if (doctor == null) {
            throw new BusinessException(ResultCode.DOCTOR_NOT_FOUND);
        }
        return doctor;
    }
}
