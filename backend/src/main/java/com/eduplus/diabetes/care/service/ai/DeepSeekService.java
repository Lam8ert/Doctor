package com.eduplus.diabetes.care.service.ai;

import com.eduplus.diabetes.care.common.constant.AiDoctorConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * DeepSeek AI 集成服务（通过 Spring AI OpenAI 适配器）
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DeepSeekService {

    private final OpenAiChatModel chatModel;

    /**
     * 向 AI 发送消息并获取回复
     *
     * @param doctorId  医师ID（null 表示通用AI助手）
     * @param messages  历史消息列表，每个元素为 [role, content]
     * @param userMessage 当前用户消息
     * @return AI 回复内容
     */
    public String chat(Long doctorId, List<String[]> historyMessages, String userMessage) {
        try {
            // 1. 获取系统提示词
            String systemPrompt = getSystemPrompt(doctorId);

            // 2. 构建消息列表
            List<org.springframework.ai.chat.messages.Message> messages = new ArrayList<>();
            messages.add(new SystemMessage(systemPrompt));

            // 3. 添加历史消息（最近10条）
            if (historyMessages != null) {
                int start = Math.max(0, historyMessages.size() - 10);
                for (int i = start; i < historyMessages.size(); i++) {
                    String[] msg = historyMessages.get(i);
                    String role = msg[0];
                    String content = msg[1];
                    if ("user".equals(role)) {
                        messages.add(new UserMessage(content));
                    } else if ("assistant".equals(role)) {
                        messages.add(new org.springframework.ai.chat.messages.AssistantMessage(content));
                    }
                }
            }

            // 4. 添加当前用户消息
            messages.add(new UserMessage(userMessage));

            // 5. 调用 DeepSeek
            Prompt prompt = new Prompt(messages);
            ChatResponse response = chatModel.call(prompt);

            String result = response.getResult().getOutput().getContent();
            log.debug("DeepSeek 回复成功: length={}", result != null ? result.length() : 0);
            return result;

        } catch (Exception e) {
            log.error("DeepSeek 调用异常: ", e);
            return "抱歉，AI 服务暂时不可用，请稍后再试。";
        }
    }

    /**
     * 根据医师ID获取对应的系统提示词
     */
    private String getSystemPrompt(Long doctorId) {
        if (doctorId == null) {
            return AiDoctorConstants.PROMPT_ASSISTANT;
        }
        return switch (doctorId.intValue()) {
            case 1 -> AiDoctorConstants.PROMPT_ZHAO;
            case 2 -> AiDoctorConstants.PROMPT_SUN;
            case 3 -> AiDoctorConstants.PROMPT_ZHOU;
            default -> AiDoctorConstants.PROMPT_ASSISTANT;
        };
    }
}
