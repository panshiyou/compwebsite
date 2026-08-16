package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.example.common.Result;
import org.example.entity.CmsTeam;
import org.example.service.CmsTeamService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;

@RestController
@RequestMapping("/api/team")
public class TeamController {

    @Resource
    private CmsTeamService teamService;

    @GetMapping("/list")
    public Result list() {
        return Result.success(teamService.list(
                new LambdaQueryWrapper<CmsTeam>().orderByAsc(CmsTeam::getSort)));
    }
}
