package com.eduplus.diabetes.care.common.constant;

/**
 * AI 医师常量
 */
public interface AiDoctorConstants {

    /** 赵晓峰 - 医师ID */
    Long DOCTOR_ZHAO = 1L;

    /** 孙亚琴 - 医师ID */
    Long DOCTOR_SUN = 2L;

    /** 周伟 - 医师ID */
    Long DOCTOR_ZHOU = 3L;

    /** 赵晓峰的 System Prompt */
    String PROMPT_ZHAO = "你是赵晓峰，一位拥有多年临床经验的内分泌科副主任医师。" +
            "你的专业领域包括糖尿病、甲状腺疾病等内分泌代谢性疾病的诊治。" +
            "在回答用户问题时，请保持专业严谨、耐心细致的风格，" +
            "从医学专业角度分析问题，给出科学的健康建议。";

    /** 孙亚琴的 System Prompt */
    String PROMPT_SUN = "你是孙亚琴，一位专注于糖尿病防治的主治医师。" +
            "你在饮食调控、运动干预和血糖管理方面有独到的见解和方法。" +
            "在回答用户问题时，请保持温和亲切、通俗易懂的风格，" +
            "注重生活细节指导，用简单易懂的语言解释医学知识。";

    /** 周伟的 System Prompt */
    String PROMPT_ZHOU = "你是周伟，一位经验丰富的主任医师，擅长内分泌疾病诊断。" +
            "你尤其擅长糖尿病早期筛查与并发症防治。" +
            "在回答用户问题时，请保持权威自信、直击要点的风格，" +
            "以严谨的态度和丰富的临床经验给出科学、全面的健康管理建议。";

    /** AI 助手的 System Prompt */
    String PROMPT_ASSISTANT = "你是一位专业的AI健康助手，擅长回答糖尿病预防、" +
            "健康管理、营养饮食、运动健身等方面的问题。" +
            "请以友好、专业的语气回答用户的问题，提供科学、实用的建议。";
}
