package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.example.common.Result;
import org.example.entity.CmsProduct;
import org.example.service.CmsProductService;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Resource
    private CmsProductService productService;

    @GetMapping("/list")
    public Result list() {
        List<CmsProduct> list = productService.list(
                new LambdaQueryWrapper<CmsProduct>().eq(CmsProduct::getStatus, 1)
                        .orderByAsc(CmsProduct::getSort));
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result detail(@PathVariable Long id) {
        return Result.success(productService.getById(id));
    }
}
