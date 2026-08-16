package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.example.common.Result;
import org.example.entity.CmsCategory;
import org.example.service.CmsCategoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    @Resource
    private CmsCategoryService categoryService;

    @GetMapping("/list")
    public Result list() {
        return Result.success(categoryService.list(
                new LambdaQueryWrapper<CmsCategory>().orderByAsc(CmsCategory::getSort)));
    }
}
