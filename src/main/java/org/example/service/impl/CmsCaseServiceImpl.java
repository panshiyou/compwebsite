package org.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.entity.CmsCase;
import org.example.mapper.CmsCaseMapper;
import org.example.service.CmsCaseService;
import org.springframework.stereotype.Service;

@Service
public class CmsCaseServiceImpl extends ServiceImpl<CmsCaseMapper, CmsCase> implements CmsCaseService {
}
