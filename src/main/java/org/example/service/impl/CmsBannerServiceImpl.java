package org.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.entity.CmsBanner;
import org.example.mapper.CmsBannerMapper;
import org.example.service.CmsBannerService;
import org.springframework.stereotype.Service;

@Service
public class CmsBannerServiceImpl extends ServiceImpl<CmsBannerMapper, CmsBanner> implements CmsBannerService {
}
