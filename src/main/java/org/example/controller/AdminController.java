package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.common.JwtUtils;
import org.example.common.Result;
import org.example.entity.*;
import org.example.service.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Resource private SysAdminService adminService;
    @Resource private JwtUtils jwtUtils;
    @Resource private CmsBannerService bannerService;
    @Resource private CmsCategoryService categoryService;
    @Resource private CmsArticleService articleService;
    @Resource private CmsProductService productService;
    @Resource private CmsCaseService caseService;
    @Resource private CmsTeamService teamService;
    @Resource private SysConfigService configService;
    @Resource private CmsMessageService messageService;
    @Resource private SysFileService fileService;

    // ==================== 登录 ====================
    @PostMapping("/login")
    public Result login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        SysAdmin admin = adminService.login(username, password);
        if (admin == null) {
            return Result.error(401, "账号或密码错误");
        }
        String token = jwtUtils.generateToken(admin.getId(), admin.getUsername());
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("nickname", admin.getNickname());
        data.put("username", admin.getUsername());
        return Result.success(data);
    }

    // ==================== 管理员管理 ====================
    @GetMapping("/admin/list")
    public Result adminList(@RequestParam(defaultValue = "1") Integer page,
                            @RequestParam(defaultValue = "10") Integer size) {
        Page<SysAdmin> p = new Page<>(page, size);
        IPage<SysAdmin> result = adminService.page(p,
                new LambdaQueryWrapper<SysAdmin>().orderByDesc(SysAdmin::getCreateTime));
        return Result.success(result);
    }

    @PostMapping("/admin/save")
    public Result adminSave(@RequestBody SysAdmin admin) {
        if (admin.getId() != null) {
            SysAdmin exist = adminService.getById(admin.getId());
            if (admin.getPassword() != null && !admin.getPassword().isEmpty()) {
                exist.setPassword(adminService.encodePassword(admin.getPassword()));
            }
            exist.setUsername(admin.getUsername());
            exist.setNickname(admin.getNickname());
            exist.setStatus(admin.getStatus());
            adminService.updateById(exist);
        } else {
            admin.setPassword(adminService.encodePassword(admin.getPassword()));
            adminService.save(admin);
        }
        return Result.success();
    }

    @DeleteMapping("/admin/delete/{id}")
    public Result adminDelete(@PathVariable Long id) {
        adminService.removeById(id);
        return Result.success();
    }

    // ==================== 轮播图管理 ====================
    @GetMapping("/banner/list")
    public Result bannerList() {
        return Result.success(bannerService.list(
                new LambdaQueryWrapper<CmsBanner>().orderByAsc(CmsBanner::getSort)));
    }

    @PostMapping("/banner/save")
    public Result bannerSave(@RequestBody CmsBanner banner) {
        bannerService.saveOrUpdate(banner);
        return Result.success();
    }

    @DeleteMapping("/banner/delete/{id}")
    public Result bannerDelete(@PathVariable Long id) {
        bannerService.removeById(id);
        return Result.success();
    }

    // ==================== 分类管理 ====================
    @GetMapping("/category/list")
    public Result categoryList() {
        return Result.success(categoryService.list(
                new LambdaQueryWrapper<CmsCategory>().orderByAsc(CmsCategory::getSort)));
    }

    @PostMapping("/category/save")
    public Result categorySave(@RequestBody CmsCategory category) {
        categoryService.saveOrUpdate(category);
        return Result.success();
    }

    @DeleteMapping("/category/delete/{id}")
    public Result categoryDelete(@PathVariable Long id) {
        categoryService.removeById(id);
        return Result.success();
    }

    // ==================== 文章管理 ====================
    @GetMapping("/article/list")
    public Result articleList(@RequestParam(defaultValue = "1") Integer page,
                              @RequestParam(defaultValue = "10") Integer size,
                              Long categoryId, String keyword) {
        Page<CmsArticle> p = new Page<>(page, size);
        LambdaQueryWrapper<CmsArticle> wrapper = new LambdaQueryWrapper<CmsArticle>()
                .orderByDesc(CmsArticle::getSort)
                .orderByDesc(CmsArticle::getCreateTime);
        if (categoryId != null && categoryId > 0) {
            wrapper.eq(CmsArticle::getCategoryId, categoryId);
        }
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.like(CmsArticle::getTitle, keyword);
        }
        return Result.success(articleService.page(p, wrapper));
    }

    @PostMapping("/article/save")
    public Result articleSave(@RequestBody CmsArticle article) {
        articleService.saveOrUpdate(article);
        return Result.success();
    }

    @DeleteMapping("/article/delete/{id}")
    public Result articleDelete(@PathVariable Long id) {
        articleService.removeById(id);
        return Result.success();
    }

    // ==================== 产品管理 ====================
    @GetMapping("/product/list")
    public Result productList(@RequestParam(defaultValue = "1") Integer page,
                              @RequestParam(defaultValue = "10") Integer size) {
        Page<CmsProduct> p = new Page<>(page, size);
        return Result.success(productService.page(p,
                new LambdaQueryWrapper<CmsProduct>().orderByAsc(CmsProduct::getSort)));
    }

    @PostMapping("/product/save")
    public Result productSave(@RequestBody CmsProduct product) {
        productService.saveOrUpdate(product);
        return Result.success();
    }

    @DeleteMapping("/product/delete/{id}")
    public Result productDelete(@PathVariable Long id) {
        productService.removeById(id);
        return Result.success();
    }

    // ==================== 案例管理 ====================
    @GetMapping("/case/list")
    public Result caseList(@RequestParam(defaultValue = "1") Integer page,
                           @RequestParam(defaultValue = "10") Integer size) {
        Page<CmsCase> p = new Page<>(page, size);
        return Result.success(caseService.page(p,
                new LambdaQueryWrapper<CmsCase>().orderByAsc(CmsCase::getSort)));
    }

    @PostMapping("/case/save")
    public Result caseSave(@RequestBody CmsCase cmsCase) {
        caseService.saveOrUpdate(cmsCase);
        return Result.success();
    }

    @DeleteMapping("/case/delete/{id}")
    public Result caseDelete(@PathVariable Long id) {
        caseService.removeById(id);
        return Result.success();
    }

    // ==================== 团队管理 ====================
    @GetMapping("/team/list")
    public Result teamList() {
        return Result.success(teamService.list(
                new LambdaQueryWrapper<CmsTeam>().orderByAsc(CmsTeam::getSort)));
    }

    @PostMapping("/team/save")
    public Result teamSave(@RequestBody CmsTeam team) {
        teamService.saveOrUpdate(team);
        return Result.success();
    }

    @DeleteMapping("/team/delete/{id}")
    public Result teamDelete(@PathVariable Long id) {
        teamService.removeById(id);
        return Result.success();
    }

    // ==================== 配置管理 ====================
    @GetMapping("/config/list")
    public Result configList() {
        return Result.success(configService.list());
    }

    @PostMapping("/config/save")
    public Result configSave(@RequestBody SysConfig config) {
        configService.saveOrUpdate(config);
        return Result.success();
    }

    // ==================== 留言管理 ====================
    @GetMapping("/message/list")
    public Result messageList(@RequestParam(defaultValue = "1") Integer page,
                              @RequestParam(defaultValue = "10") Integer size) {
        Page<CmsMessage> p = new Page<>(page, size);
        return Result.success(messageService.page(p,
                new LambdaQueryWrapper<CmsMessage>().orderByDesc(CmsMessage::getCreateTime)));
    }

    @PutMapping("/message/read/{id}")
    public Result messageRead(@PathVariable Long id) {
        CmsMessage msg = messageService.getById(id);
        if (msg != null) {
            msg.setReadStatus(1);
            messageService.updateById(msg);
        }
        return Result.success();
    }

    @DeleteMapping("/message/delete/{id}")
    public Result messageDelete(@PathVariable Long id) {
        messageService.removeById(id);
        return Result.success();
    }

    // ==================== 文件管理 ====================
    @GetMapping("/file/list")
    public Result fileList(@RequestParam(defaultValue = "1") Integer page,
                           @RequestParam(defaultValue = "10") Integer size) {
        Page<SysFile> p = new Page<>(page, size);
        return Result.success(fileService.page(p,
                new LambdaQueryWrapper<SysFile>().orderByDesc(SysFile::getCreateTime)));
    }

    @PostMapping("/file/upload")
    public Result fileUpload(@RequestParam("file") MultipartFile file) {
        return Result.success(fileService.upload(file));
    }

    @DeleteMapping("/file/delete/{id}")
    public Result fileDelete(@PathVariable Long id) {
        fileService.removeById(id);
        return Result.success();
    }

    // ==================== 控制台统计 ====================
    @GetMapping("/dashboard")
    public Result dashboard() {
        Map<String, Object> data = new HashMap<>();
        data.put("articleCount", articleService.count());
        data.put("productCount", productService.count());
        data.put("caseCount", caseService.count());
        data.put("messageCount", messageService.count());
        data.put("unreadMessageCount", messageService.count(
                new LambdaQueryWrapper<CmsMessage>().eq(CmsMessage::getReadStatus, 0)));
        return Result.success(data);
    }
}
