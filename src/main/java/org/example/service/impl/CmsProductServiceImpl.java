package org.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.entity.CmsProduct;
import org.example.mapper.CmsProductMapper;
import org.example.service.CmsProductService;
import org.springframework.stereotype.Service;

@Service
public class CmsProductServiceImpl extends ServiceImpl<CmsProductMapper, CmsProduct> implements CmsProductService {
}
