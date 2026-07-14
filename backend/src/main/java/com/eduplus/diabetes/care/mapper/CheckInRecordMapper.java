package com.eduplus.diabetes.care.mapper;

import com.eduplus.diabetes.care.entity.CheckInRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.time.LocalDate;
import java.util.List;

/**
 * 打卡记录 Mapper
 */
@Mapper
public interface CheckInRecordMapper {

    int insert(CheckInRecord record);

    CheckInRecord selectByUserAndDate(@Param("userId") Long userId, @Param("date") LocalDate date);

    List<CheckInRecord> selectByUserIdAndMonth(@Param("userId") Long userId,
                                               @Param("startDate") LocalDate startDate,
                                               @Param("endDate") LocalDate endDate);

    long countByUserId(Long userId);
}
