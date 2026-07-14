package com.eduplus.diabetes.care.task;

import com.eduplus.diabetes.care.service.ai.ArticleCrawlService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.springframework.stereotype.Component;

/**
 * 资讯抓取定时任务
 * 每 12 小时执行一次（每日 08:00 和 20:00）
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ArticleCrawlJob implements Job {

    private final ArticleCrawlService articleCrawlService;

    @Override
    public void execute(JobExecutionContext context) {
        log.info("========================================");
        log.info("定时任务：开始抓取健康资讯...");
        log.info("========================================");

        int count = articleCrawlService.crawlArticles();

        log.info("========================================");
        log.info("定时任务完成：共抓取 {} 篇资讯", count);
        log.info("========================================");
    }
}
