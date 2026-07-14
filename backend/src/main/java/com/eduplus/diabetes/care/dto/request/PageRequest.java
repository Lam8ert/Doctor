package com.eduplus.diabetes.care.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import com.eduplus.diabetes.care.common.constant.CommonConstants;

/**
 * 分页请求 DTO
 */
@Data
public class PageRequest {

    @NotNull(message = "页码不能为空")
    @Min(value = 1, message = "页码最小为1")
    private Integer page = CommonConstants.DEFAULT_PAGE;

    @NotNull(message = "每页条数不能为空")
    @Min(value = 1, message = "每页条数最小为1")
    @Max(value = CommonConstants.MAX_SIZE, message = "每页条数最大为" + CommonConstants.MAX_SIZE)
    private Integer size = CommonConstants.DEFAULT_SIZE;

    public int getOffset() {
        return (page - 1) * size;
    }
}
