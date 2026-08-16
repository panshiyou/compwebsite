package org.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.entity.CmsCategory;
import org.example.mapper.CmsCategoryMapper;
import org.example.service.CmsCategoryService;
import org.springframework.stereotype.Service;

@Service
public class CmsCategoryServiceImpl extends ServiceImpl<CmsCategoryMapper, CmsCategory> implements CmsCategoryService {
}
