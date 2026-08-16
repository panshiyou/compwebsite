package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.example.common.Result;
import org.example.entity.CmsCase;
import org.example.service.CmsCaseService;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/api/case")
public class CaseController {

    @Resource
    private CmsCaseService caseService;

    @GetMapping("/list")
    public Result list() {
        List<CmsCase> list = caseService.list(
                new LambdaQueryWrapper<CmsCase>().eq(CmsCase::getStatus, 1)
                        .orderByAsc(CmsCase::getSort));
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result detail(@PathVariable Long id) {
        return Result.success(caseService.getById(id));
    }
}
