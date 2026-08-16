package org.example.controller;

import org.example.common.Result;
import org.example.entity.CmsArticle;
import org.example.service.CmsArticleService;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;

@RestController
@RequestMapping("/api/article")
public class ArticleController {

    @Resource
    private CmsArticleService articleService;

    @GetMapping("/list")
    public Result list(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer size,
                       Long categoryId) {
        return Result.success(articleService.getArticleList(page, size, categoryId));
    }

    @GetMapping("/{id}")
    public Result detail(@PathVariable Long id) {
        CmsArticle article = articleService.getById(id);
        if (article != null && article.getStatus() == 1) {
            article.setClick(article.getClick() + 1);
            articleService.updateById(article);
        }
        return Result.success(article);
    }
}
