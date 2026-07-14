package com.eduplus.diabetes.care.mapper;

import com.eduplus.diabetes.care.entity.ScheduledTaskLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 定时任务日志 Mapper
 */
@Mapper
public interface ScheduledTaskLogMapper {

    int insert(ScheduledTaskLog log);

    List<ScheduledTaskLog> selectByTaskName(@Param("taskName") String taskName,
                                            @Param("limit") Integer limit);
}
