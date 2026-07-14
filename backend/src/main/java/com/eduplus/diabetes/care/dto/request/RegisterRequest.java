package com.eduplus.diabetes.care.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 用户注册请求 DTO
 */
@Data
public class RegisterRequest {

    @NotBlank(message = "用户名不能为空")
    @Size(min = 3, max = 50, message = "用户名长度应在3-50个字符之间")
    @Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "用户名只能包含字母、数字和下划线")
    private String username;

    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 50, message = "密码长度应在6-50个字符之间")
    private String password;

    private String nickname;
    private String phone;
    private Integer age;
    private java.math.BigDecimal height;
    private java.math.BigDecimal weight;
    private String dietaryHabits;
    private java.math.BigDecimal fastingBloodSugar;
    private Integer bloodPressureSystolic;
    private Integer bloodPressureDiastolic;
}
