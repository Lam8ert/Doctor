package com.eduplus.diabetes.care.service.ai;

import com.eduplus.diabetes.care.entity.HealthPlan;
import com.eduplus.diabetes.care.entity.User;
import com.eduplus.diabetes.care.entity.UserLifestyle;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * AI 生活方案生成服务
 * 根据用户信息 + 生活习惯，调用 DeepSeek 生成个性化方案
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class HealthPlanAiService {

    private final OpenAiChatModel chatModel;

    private static final String PLAN_SYSTEM_PROMPT = """
            你是一位专业的糖尿病防治健康管理专家。请根据用户提供的个人信息和生活习惯，
            为其生成一份个性化的健康生活方案。
            
            方案需要包含以下四个部分，每部分内容应具体、可操作：
            
            1. **饮食管理（dietPlan）**：
               - 根据血糖值、身高体重、口味偏好给出具体饮食建议
               - 建议每日三餐的搭配原则
               - 推荐和限制的食物清单
               - 进食时间和份量建议
            
            2. **运动管理（exercisePlan）**：
               - 根据工作类型和身体状况推荐适合的运动方式
               - 每周运动频率和时长建议
               - 运动时的注意事项
            
            3. **作息管理（sleepPlan）**：
               - 根据当前作息习惯给出优化建议
               - 推荐的睡眠时间和起床时间
               - 改善睡眠质量的小技巧
            
            4. **综合建议（aiAdvice）**：
               - 针对用户情况的综合性健康管理建议
               - 需要特别关注的风险因素
               - 定期监测的指标建议
            
            请以 JSON 格式返回，包含以下字段：
            {
              "dietPlan": "...",
              "exercisePlan": "...",
              "sleepPlan": "...",
              "aiAdvice": "..."
            }
            
            注意：返回纯 JSON，不要包含 markdown 代码块标记。
            """;

    /**
     * 生成个性化健康方案
     *
     * @param user 用户信息（含身体指标）
     * @param lifestyle 生活习惯
     * @return HealthPlan 对象
     */
    public HealthPlan generatePlan(User user, UserLifestyle lifestyle) {
        try {
            // 构建用户信息描述
            String userInfo = buildUserInfo(user, lifestyle);

            // 调用 DeepSeek
            Prompt prompt = new Prompt(List.of(
                    new SystemMessage(PLAN_SYSTEM_PROMPT),
                    new UserMessage(userInfo)
            ));

            ChatResponse response = chatModel.call(prompt);
            String result = response.getResult().getOutput().getContent();

            // 解析 JSON 并构建方案
            return parsePlanResult(result, user.getId());

        } catch (Exception e) {
            log.error("AI 方案生成失败: ", e);
            // 返回默认方案
            return HealthPlan.builder()
                    .userId(user.getId())
                    .dietPlan("建议控制碳水化合物摄入，增加膳食纤维，少食多餐。")
                    .exercisePlan("建议每周至少150分钟中等强度有氧运动。")
                    .sleepPlan("建议22:30前入睡，保证7-8小时睡眠。")
                    .aiAdvice("请保持良好的生活习惯，定期监测血糖。")
                    .build();
        }
    }

    /**
     * 构建用户信息描述
     */
    private String buildUserInfo(User user, UserLifestyle lifestyle) {
        StringBuilder sb = new StringBuilder();
        sb.append("请为以下用户生成健康方案：\n\n");

        sb.append("【基本信息】\n");
        sb.append("- 年龄：").append(user.getAge()).append("岁\n");
        sb.append("- 身高：").append(user.getHeight()).append("cm\n");
        sb.append("- 体重：").append(user.getWeight()).append("kg\n");
        sb.append("- 空腹血糖：").append(user.getFastingBloodSugar()).append("mmol/L\n");
        sb.append("- 血压：").append(user.getBloodPressureSystolic())
                .append("/").append(user.getBloodPressureDiastolic()).append("mmHg\n");
        sb.append("- 饮食习惯：").append(user.getDietaryHabits()).append("\n\n");

        if (lifestyle != null) {
            sb.append("【生活习惯】\n");
            sb.append("- 作息习惯：").append(lifestyle.getSleepHabit()).append("\n");
            sb.append("- 口味偏好：").append(lifestyle.getTastePreference()).append("\n");
            sb.append("- 工作类型：").append(lifestyle.getWorkType()).append("\n");
            if (lifestyle.getWorkDescription() != null) {
                sb.append("- 工作说明：").append(lifestyle.getWorkDescription()).append("\n");
            }
        }

        return sb.toString();
    }

    /**
     * 解析 AI 返回的 JSON 结果
     */
    private HealthPlan parsePlanResult(String json, Long userId) {
        try {
            // 清理 JSON
            String cleaned = json.trim();
            if (cleaned.startsWith("```json")) cleaned = cleaned.substring(7);
            else if (cleaned.startsWith("```")) cleaned = cleaned.substring(3);
            if (cleaned.endsWith("```")) cleaned = cleaned.substring(0, cleaned.length() - 3);
            cleaned = cleaned.trim();

            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            com.fasterxml.jackson.databind.JsonNode node = mapper.readTree(cleaned);

            return HealthPlan.builder()
                    .userId(userId)
                    .dietPlan(getJsonText(node, "dietPlan"))
                    .exercisePlan(getJsonText(node, "exercisePlan"))
                    .sleepPlan(getJsonText(node, "sleepPlan"))
                    .aiAdvice(getJsonText(node, "aiAdvice"))
                    .build();

        } catch (Exception e) {
            log.warn("解析 AI 方案 JSON 失败: {}", e.getMessage());
            return HealthPlan.builder()
                    .userId(userId)
                    .dietPlan("控制碳水化合物摄入，增加膳食纤维，少食多餐。")
                    .exercisePlan("每周至少150分钟中等强度有氧运动。")
                    .sleepPlan("22:30前入睡，保证7-8小时睡眠。")
                    .aiAdvice("保持良好的生活习惯，定期监测血糖。")
                    .build();
        }
    }

    private String getJsonText(com.fasterxml.jackson.databind.JsonNode node, String field) {
        com.fasterxml.jackson.databind.JsonNode value = node.get(field);
        return value != null ? value.asText() : null;
    }
}
