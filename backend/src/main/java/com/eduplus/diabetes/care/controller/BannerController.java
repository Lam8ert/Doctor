package com.eduplus.diabetes.care.controller;

import com.eduplus.diabetes.care.common.result.Result;
import com.eduplus.diabetes.care.dto.response.PageResponse;
import com.eduplus.diabetes.care.entity.Banner;
import com.eduplus.diabetes.care.service.BannerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 轮播图 Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/banners")
@RequiredArgsConstructor
public class BannerController {

    private final BannerService bannerService;

    /**
     * 获取轮播图列表
     * GET /api/banners
     */
    @GetMapping
    public Result<List<Banner>> listBanners() {
        List<Banner> banners = bannerService.getActiveBanners();
        return Result.success(banners);
    }
}
