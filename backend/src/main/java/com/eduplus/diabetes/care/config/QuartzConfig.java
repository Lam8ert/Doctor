package com.eduplus.diabetes.care.config;

import com.eduplus.diabetes.care.task.ArticleCrawlJob;
import lombok.extern.slf4j.Slf4j;
import org.quartz.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Quartz 定时任务配置
 */
@Slf4j
@Configuration
public class QuartzConfig {

    /**
     * 资讯抓取任务详情
     */
    @Bean
    public JobDetail articleCrawlJobDetail() {
        return JobBuilder.newJob(ArticleCrawlJob.class)
                .withIdentity("articleCrawlJob", "crawlGroup")
                .withDescription("健康资讯抓取任务 - 每12小时执行一次")
                .storeDurably()
                .build();
    }

    /**
     * 资讯抓取触发器 - 每天 08:00 和 20:00 执行
     */
    @Bean
    public Trigger articleCrawlTrigger() {
        // Cron 表达式：秒 分 时 日 月 周
        // 0 0 8,20 * * ?  => 每天 08:00 和 20:00 执行
        CronScheduleBuilder scheduleBuilder = CronScheduleBuilder.cronSchedule("0 0 8,20 * * ?");

        return TriggerBuilder.newTrigger()
                .forJob(articleCrawlJobDetail())
                .withIdentity("articleCrawlTrigger", "crawlGroup")
                .withDescription("每天 08:00 和 20:00 执行")
                .withSchedule(scheduleBuilder)
                .build();
    }
}
