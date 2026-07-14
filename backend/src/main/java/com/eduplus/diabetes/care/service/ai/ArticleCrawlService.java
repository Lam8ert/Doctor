package com.eduplus.diabetes.care.service.ai;

import com.eduplus.diabetes.care.entity.HealthArticle;
import com.eduplus.diabetes.care.entity.ScheduledTaskLog;
import com.eduplus.diabetes.care.mapper.HealthArticleMapper;
import com.eduplus.diabetes.care.mapper.ScheduledTaskLogMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * AI 资讯抓取服务
 * 通过 DeepSeek 获取最新的糖尿病/健康相关资讯
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ArticleCrawlService {

    private final OpenAiChatModel chatModel;
    private final HealthArticleMapper articleMapper;
    private final ScheduledTaskLogMapper taskLogMapper;

    private static final String CRAWL_PROMPT = """
            你是一个专业的健康资讯编辑。请从网络中检索最新的糖尿病防治和健康管理相关的文章。
            请以 JSON 数组格式返回 3-5 条资讯，每条资讯包含以下字段：
            - title: 文章标题
            - summary: 文章摘要（50-100字）
            - content: 文章正文（200-300字，科普性质）
            - sourceName: 来源名称
            - tags: 标签（用逗号分隔）
            
            注意：
            1. 内容必须是客观、科学、准确的健康科普信息
            2. 不要直接复制受版权保护的内容，用自己的话重新组织
            3. 重点关注糖尿病防治、饮食管理、运动健康等领域
            4. 返回纯 JSON 格式，不要包含 markdown 代码块标记
            """;

    /**
     * 执行资讯抓取
     * @return 抓取的文章数量
     */
    public int crawlArticles() {
        LocalDateTime startTime = LocalDateTime.now();
        int articleCount = 0;

        try {
            log.info("开始执行资讯抓取任务...");

            // 调用 DeepSeek 获取资讯
            Prompt prompt = new Prompt(List.of(
                    new SystemMessage(CRAWL_PROMPT),
                    new UserMessage("请检索最新的糖尿病防治和健康管理资讯，返回 JSON 格式数据。")
            ));

            ChatResponse response = chatModel.call(prompt);
            String result = response.getResult().getOutput().getContent();

            // 解析并保存文章
            articleCount = parseAndSaveArticles(result);

            // 记录成功日志
            ScheduledTaskLog taskLog = ScheduledTaskLog.builder()
                    .taskName("article-crawl")
                    .status("SUCCESS")
                    .message(String.format("成功抓取 %d 篇资讯", articleCount))
                    .startedAt(startTime)
                    .finishedAt(LocalDateTime.now())
                    .build();
            taskLogMapper.insert(taskLog);

            log.info("资讯抓取完成: 共抓取 {} 篇", articleCount);

        } catch (Exception e) {
            log.error("资讯抓取失败: ", e);

            // 记录失败日志
            ScheduledTaskLog taskLog = ScheduledTaskLog.builder()
                    .taskName("article-crawl")
                    .status("FAILED")
                    .message("抓取失败: " + e.getMessage())
                    .startedAt(startTime)
                    .finishedAt(LocalDateTime.now())
                    .build();
            taskLogMapper.insert(taskLog);
        }

        return articleCount;
    }

    /**
     * 解析 AI 返回的 JSON 并保存文章
     */
    private int parseAndSaveArticles(String jsonContent) {
        int count = 0;
        try {
            // 清理 JSON（移除可能的 markdown 标记）
            String cleaned = jsonContent.trim();
            if (cleaned.startsWith("```json")) {
                cleaned = cleaned.substring(7);
            }
            if (cleaned.startsWith("```")) {
                cleaned = cleaned.substring(3);
            }
            if (cleaned.endsWith("```")) {
                cleaned = cleaned.substring(0, cleaned.length() - 3);
            }
            cleaned = cleaned.trim();

            // 简单 JSON 解析
            if (cleaned.startsWith("[")) {
                com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
                List<com.fasterxml.jackson.databind.JsonNode> articles = mapper.readValue(
                        cleaned,
                        new com.fasterxml.jackson.core.type.TypeReference<List<com.fasterxml.jackson.databind.JsonNode>>() {}
                );

                for (com.fasterxml.jackson.databind.JsonNode node : articles) {
                    HealthArticle article = HealthArticle.builder()
                            .title(getJsonText(node, "title"))
                            .summary(getJsonText(node, "summary"))
                            .content(getJsonText(node, "content"))
                            .sourceName(getJsonText(node, "sourceName"))
                            .tags(getJsonText(node, "tags"))
                            .status(0) // 草稿，需审核
                            .isCrawled(1)
                            .publishedAt(LocalDateTime.now())
                            .build();

                    if (article.getTitle() != null && !article.getTitle().isBlank()) {
                        articleMapper.insert(article);
                        count++;
                    }
                }
            }
        } catch (Exception e) {
            log.warn("解析 AI 返回的资讯 JSON 失败: {}", e.getMessage());
        }
        return count;
    }

    private String getJsonText(com.fasterxml.jackson.databind.JsonNode node, String field) {
        com.fasterxml.jackson.databind.JsonNode value = node.get(field);
        return value != null ? value.asText() : null;
    }
}
