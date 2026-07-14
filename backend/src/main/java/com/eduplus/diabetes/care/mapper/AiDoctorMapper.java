package com.eduplus.diabetes.care.mapper;

import com.eduplus.diabetes.care.entity.AiDoctor;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

/**
 * AI 医师 Mapper
 */
@Mapper
public interface AiDoctorMapper {

    List<AiDoctor> selectActiveDoctors();

    AiDoctor selectById(Long id);
}
