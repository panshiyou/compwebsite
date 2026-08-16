package org.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.entity.CmsTeam;
import org.example.mapper.CmsTeamMapper;
import org.example.service.CmsTeamService;
import org.springframework.stereotype.Service;

@Service
public class CmsTeamServiceImpl extends ServiceImpl<CmsTeamMapper, CmsTeam> implements CmsTeamService {
}
