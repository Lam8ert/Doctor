package com.eduplus.diabetes.care.mapper;

import com.eduplus.diabetes.care.entity.DiabetesRiskAssessment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 风险评估 Mapper
 */
@Mapper
public interface DiabetesRiskAssessmentMapper {

    int insert(DiabetesRiskAssessment assessment);

    List<DiabetesRiskAssessment> selectByUserId(@Param("userId") Long userId,
                                                @Param("limit") Integer limit);
}
