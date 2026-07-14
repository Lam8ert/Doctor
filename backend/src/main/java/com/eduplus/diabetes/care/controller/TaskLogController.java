package com.eduplus.diabetes.care.controller;

import com.eduplus.diabetes.care.common.result.Result;
import com.eduplus.diabetes.care.entity.ScheduledTaskLog;
import com.eduplus.diabetes.care.mapper.ScheduledTaskLogMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 定时任务日志 Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/task-logs")
@RequiredArgsConstructor
public class TaskLogController {

    private final ScheduledTaskLogMapper taskLogMapper;

    /**
     * 获取任务日志
     * GET /api/task-logs?taskName=article-crawl
     */
    @GetMapping
    public Result<List<ScheduledTaskLog>> getTaskLogs(
            @RequestParam(defaultValue = "article-crawl") String taskName) {
        List<ScheduledTaskLog> logs = taskLogMapper.selectByTaskName(taskName, 20);
        return Result.success(logs);
    }
}
