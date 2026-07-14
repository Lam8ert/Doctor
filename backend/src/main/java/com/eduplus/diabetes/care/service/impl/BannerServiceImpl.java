package com.eduplus.diabetes.care.service.impl;

import com.eduplus.diabetes.care.entity.Banner;
import com.eduplus.diabetes.care.mapper.BannerMapper;
import com.eduplus.diabetes.care.service.BannerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 轮播图 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BannerServiceImpl implements BannerService {

    private final BannerMapper bannerMapper;

    @Override
    public List<Banner> getActiveBanners() {
        return bannerMapper.selectActiveBanners();
    }
}
