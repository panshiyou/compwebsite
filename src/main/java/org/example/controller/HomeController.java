package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.example.common.Result;
import org.example.entity.CmsArticle;
import org.example.entity.CmsBanner;
import org.example.entity.CmsCase;
import org.example.entity.CmsProduct;
import org.example.service.CmsArticleService;
import org.example.service.CmsBannerService;
import org.example.service.CmsCaseService;
import org.example.service.CmsProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/home")
public class HomeController {

    @Resource
    private CmsBannerService bannerService;
    @Resource
    private CmsProductService productService;
    @Resource
    private CmsCaseService caseService;
    @Resource
    private CmsArticleService articleService;

    @GetMapping("/data")
    public Result data() {
        Map<String, Object> map = new HashMap<>();

        List<CmsBanner> banners = bannerService.list(
                new LambdaQueryWrapper<CmsBanner>().eq(CmsBanner::getStatus, 1)
                        .orderByAsc(CmsBanner::getSort));
        map.put("banners", banners);

        List<CmsProduct> products = productService.list(
                new LambdaQueryWrapper<CmsProduct>().eq(CmsProduct::getStatus, 1)
                        .orderByAsc(CmsProduct::getSort).last("limit 6"));
        map.put("products", products);

        List<CmsCase> cases = caseService.list(
                new LambdaQueryWrapper<CmsCase>().eq(CmsCase::getStatus, 1)
                        .orderByAsc(CmsCase::getSort).last("limit 6"));
        map.put("cases", cases);

        List<CmsArticle> articles = articleService.list(
                new LambdaQueryWrapper<CmsArticle>().eq(CmsArticle::getStatus, 1)
                        .orderByDesc(CmsArticle::getCreateTime).last("limit 6"));
        map.put("articles", articles);

        return Result.success(map);
    }
}
