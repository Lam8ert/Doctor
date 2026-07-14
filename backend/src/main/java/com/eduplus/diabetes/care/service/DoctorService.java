package com.eduplus.diabetes.care.service;

import com.eduplus.diabetes.care.entity.AiDoctor;
import java.util.List;

/**
 * AI 医师 Service 接口
 */
public interface DoctorService {

    /**
     * 获取所有启用的医师列表
     */
    List<AiDoctor> getActiveDoctors();

    /**
     * 根据 ID 获取医师详情
     */
    AiDoctor getDoctorById(Long id);
}
