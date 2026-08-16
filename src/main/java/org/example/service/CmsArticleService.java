package org.example.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import org.example.entity.CmsArticle;

public interface CmsArticleService extends IService<CmsArticle> {
    IPage<CmsArticle> getArticleList(Integer page, Integer size, Long categoryId);
}
