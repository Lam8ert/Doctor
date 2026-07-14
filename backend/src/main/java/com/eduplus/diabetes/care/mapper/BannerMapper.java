package com.eduplus.diabetes.care.mapper;

import com.eduplus.diabetes.care.entity.Banner;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

/**
 * 轮播图 Mapper
 */
@Mapper
public interface BannerMapper {

    List<Banner> selectActiveBanners();
}
