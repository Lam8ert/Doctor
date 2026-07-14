package com.eduplus.diabetes.care.mapper;

import com.eduplus.diabetes.care.entity.HealthPlan;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 健康生活方案 Mapper
 */
@Mapper
public interface HealthPlanMapper {

    int insert(HealthPlan plan);

    HealthPlan selectById(Long id);

    HealthPlan selectActiveByUserId(Long userId);

    List<HealthPlan> selectByUserId(Long userId);

    int deactivateByUserId(@Param("userId") Long userId);
}
