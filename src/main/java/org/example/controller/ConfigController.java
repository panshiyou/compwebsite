package org.example.controller;

import org.example.common.Result;
import org.example.service.SysConfigService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;

@RestController
@RequestMapping("/api/config")
public class ConfigController {

    @Resource
    private SysConfigService configService;

    @GetMapping("/info")
    public Result info() {
        return Result.success(configService.getAllConfig());
    }
}
