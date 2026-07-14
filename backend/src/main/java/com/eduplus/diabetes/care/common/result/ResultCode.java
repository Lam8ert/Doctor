package com.eduplus.diabetes.care.common.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 统一响应状态码
 */
@Getter
@AllArgsConstructor
public enum ResultCode {

    SUCCESS(200, "操作成功"),
    CREATED(201, "创建成功"),
    BAD_REQUEST(400, "请求参数不正确"),
    UNAUTHORIZED(401, "未登录或Token已过期"),
    FORBIDDEN(403, "没有权限访问"),
    NOT_FOUND(404, "请求的资源不存在"),
    METHOD_NOT_ALLOWED(405, "请求方法不允许"),
    CONFLICT(409, "资源冲突"),
    INTERNAL_SERVER_ERROR(500, "服务器内部错误"),
    SERVICE_UNAVAILABLE(503, "服务暂不可用"),

    // 业务异常码 (1001~1999)
    USER_NOT_FOUND(1001, "用户不存在"),
    USERNAME_EXISTS(1002, "用户名已存在"),
    PASSWORD_ERROR(1003, "密码错误"),
    USER_DISABLED(1004, "用户已被禁用"),
    TOKEN_EXPIRED(1005, "Token已过期"),
    TOKEN_INVALID(1006, "Token无效"),
    DUPLICATE_CHECKIN(1007, "今日已打卡"),
    PLAN_NOT_FOUND(1008, "生活方案不存在"),
    ARTICLE_NOT_FOUND(1009, "文章不存在"),
    FAVORITE_EXISTS(1010, "已收藏该文章"),
    FAVORITE_NOT_FOUND(1011, "收藏记录不存在"),
    SESSION_NOT_FOUND(1012, "会话不存在"),
    DOCTOR_NOT_FOUND(1013, "医师不存在"),
    LIFESTYLE_NOT_FOUND(1014, "生活习惯记录不存在"),
    AI_SERVICE_ERROR(1015, "AI服务调用异常");

    private final int code;
    private final String message;
}
