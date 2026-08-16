package org.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.entity.CmsArticle;
import org.example.mapper.CmsArticleMapper;
import org.example.service.CmsArticleService;
import org.springframework.stereotype.Service;

@Service
public class CmsArticleServiceImpl extends ServiceImpl<CmsArticleMapper, CmsArticle> implements CmsArticleService {

    @Override
    public IPage<CmsArticle> getArticleList(Integer page, Integer size, Long categoryId) {
        Page<CmsArticle> pageParam = new Page<>(page, size);
        LambdaQueryWrapper<CmsArticle> wrapper = new LambdaQueryWrapper<CmsArticle>()
                .eq(CmsArticle::getStatus, 1)
                .orderByDesc(CmsArticle::getSort)
                .orderByDesc(CmsArticle::getCreateTime);
        if (categoryId != null && categoryId > 0) {
            wrapper.eq(CmsArticle::getCategoryId, categoryId);
        }
        return page(pageParam, wrapper);
    }
}
