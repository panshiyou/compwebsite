package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.example.common.Result;
import org.example.entity.CmsBanner;
import org.example.service.CmsBannerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;

@RestController
@RequestMapping("/api/banner")
public class BannerController {

    @Resource
    private CmsBannerService bannerService;

    @GetMapping("/list")
    public Result list() {
        return Result.success(bannerService.list(
                new LambdaQueryWrapper<CmsBanner>().eq(CmsBanner::getStatus, 1)
                        .orderByAsc(CmsBanner::getSort)));
    }
}
