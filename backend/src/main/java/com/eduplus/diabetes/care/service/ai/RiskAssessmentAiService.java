package com.eduplus.diabetes.care.service.ai;

import com.eduplus.diabetes.care.dto.request.RiskAssessmentRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * AI 糖尿病风险评估服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class RiskAssessmentAiService {

    private final OpenAiChatModel chatModel;

    private static final String RISK_SYSTEM_PROMPT = """
            你是一位内分泌科专家，擅长糖尿病风险评估。请根据用户提供的身体指标，
            评估其患糖尿病的风险等级。
            
            请以 JSON 格式返回评估结果，包含以下字段：
            {
              "riskLevel": "低风险/中风险/高风险",
              "riskScore": 0-100之间的数值,
              "aiSuggestion": "针对性的健康建议（100-200字）"
            }
            
            评估参考：
            - 低风险（0-30分）：各项指标正常，保持良好的生活习惯即可
            - 中风险（31-60分）：存在部分风险因素，建议改善生活方式
            - 高风险（61-100分）：多项指标异常，建议及时就医检查
            
            注意：返回纯 JSON，不要包含 markdown 代码块标记。
            """;

    /**
     * 评估糖尿病风险
     *
     * @param request 用户身体指标
     * @return [riskLevel, riskScore, aiSuggestion]
     */
    public String[] assessRisk(RiskAssessmentRequest request) {
        try {
            String userInfo = buildUserInfo(request);

            Prompt prompt = new Prompt(List.of(
                    new SystemMessage(RISK_SYSTEM_PROMPT),
                    new UserMessage(userInfo)
            ));

            ChatResponse response = chatModel.call(prompt);
            String result = response.getResult().getOutput().getContent();

            return parseRiskResult(result);

        } catch (Exception e) {
            log.error("AI 风险评估失败: ", e);
            // 返回基于简单规则的估算
            return generateFallbackRisk(request);
        }
    }

    /**
     * 构建用户信息描述
     */
    private String buildUserInfo(RiskAssessmentRequest request) {
        StringBuilder sb = new StringBuilder();
        sb.append("请评估以下用户的糖尿病风险：\n\n");
        sb.append("- 年龄：").append(request.getAge()).append("岁\n");
        sb.append("- 身高：").append(request.getHeight()).append("cm\n");
        sb.append("- 体重：").append(request.getWeight()).append("kg\n");
        sb.append("- 空腹血糖：").append(request.getFastingBloodSugar()).append("mmol/L\n");
        if (request.getBloodPressureSystolic() != null && request.getBloodPressureDiastolic() != null) {
            sb.append("- 血压：").append(request.getBloodPressureSystolic())
                    .append("/").append(request.getBloodPressureDiastolic()).append("mmHg\n");
        }
        return sb.toString();
    }

    /**
     * 解析 AI 返回的 JSON
     */
    private String[] parseRiskResult(String json) {
        try {
            String cleaned = json.trim();
            if (cleaned.startsWith("```json")) cleaned = cleaned.substring(7);
            else if (cleaned.startsWith("```")) cleaned = cleaned.substring(3);
            if (cleaned.endsWith("```")) cleaned = cleaned.substring(0, cleaned.length() - 3);
            cleaned = cleaned.trim();

            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            com.fasterxml.jackson.databind.JsonNode node = mapper.readTree(cleaned);

            String level = node.has("riskLevel") ? node.get("riskLevel").asText() : "低风险";
            String score = node.has("riskScore") ? node.get("riskScore").asText() : "0";
            String suggestion = node.has("aiSuggestion") ? node.get("aiSuggestion").asText() : "";

            return new String[]{level, score, suggestion};

        } catch (Exception e) {
            log.warn("解析 AI 风险评估 JSON 失败: {}", e.getMessage());
            return new String[]{"低风险", "0", "风险评估服务暂不可用，请稍后再试。"};
        }
    }

    /**
     * 降级方案：基于简单规则估算风险
     */
    private String[] generateFallbackRisk(RiskAssessmentRequest request) {
        int score = 0;

        // 年龄
        if (request.getAge() > 60) score += 25;
        else if (request.getAge() > 45) score += 15;
        else if (request.getAge() > 30) score += 5;

        // 血糖
        BigDecimal sugar = request.getFastingBloodSugar();
        if (sugar.compareTo(new BigDecimal("7.0")) > 0) score += 30;
        else if (sugar.compareTo(new BigDecimal("6.1")) > 0) score += 20;
        else if (sugar.compareTo(new BigDecimal("5.6")) > 0) score += 10;

        // BMI
        BigDecimal heightM = request.getHeight().divide(new BigDecimal("100"), 2);
        BigDecimal bmi = request.getWeight().divide(heightM.multiply(heightM), 1);
        if (bmi.compareTo(new BigDecimal("28")) > 0) score += 20;
        else if (bmi.compareTo(new BigDecimal("24")) > 0) score += 10;

        // 血压
        if (request.getBloodPressureSystolic() != null && request.getBloodPressureSystolic() > 140) score += 15;

        String level;
        if (score >= 60) level = "高风险";
        else if (score >= 30) level = "中风险";
        else level = "低风险";

        String suggestion = level.equals("高风险")
                ? "您的糖尿病风险较高，建议尽快就医进行详细检查，并在医生指导下调整生活方式。"
                : level.equals("中风险")
                ? "您存在一定的糖尿病风险因素，建议改善饮食结构，增加运动量，定期监测血糖。"
                : "您目前糖尿病风险较低，请继续保持良好的生活习惯，定期体检。";

        return new String[]{level, String.valueOf(score), suggestion};
    }
}
