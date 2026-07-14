package com.eduplus.diabetes.care.service;

import com.eduplus.diabetes.care.entity.Banner;
import java.util.List;

/**
 * 轮播图 Service 接口
 */
public interface BannerService {

    /**
     * 获取启用的轮播图列表
     */
    List<Banner> getActiveBanners();
}
