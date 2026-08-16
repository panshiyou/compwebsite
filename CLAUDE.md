# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

A full-stack technology company official website (科技公司官网) with a public-facing site and an admin CMS. The site showcases banners, products, cases, news/articles, team members, company info, and a contact/message form — all managed via a backend admin panel.

## Startup & Access

### 1. Database

MySQL 连接信息（`application.yml`）：`localhost:3306`，数据库 `tech_company_website`，root / China888

```bash
# 初始化数据库（用 Navicat 或命令行执行）
mysql -u root -pChina888 < sql/init.sql
```

### 2. Backend (Spring Boot, root directory)

```bash
mvn spring-boot:run     # 启动 → http://localhost:8080
mvn clean compile       # 仅编译
mvn clean package -DskipTests   # 打包 JAR
```

### 3. Frontend (Vue 3 + Vite, `frontend/` directory)

```bash
cd frontend
npm install             # 首次运行
npm run dev             # 启动 → http://localhost:5173
npm run build           # 生产构建
```

### Access URLs

| Page | URL |
|---|---|
| 前台首页 | http://localhost:5173 |
| 关于我们 | http://localhost:5173/about |
| 产品列表 | http://localhost:5173/product |
| 案例列表 | http://localhost:5173/case |
| 新闻资讯 | http://localhost:5173/news |
| 团队介绍 | http://localhost:5173/team |
| 联系我们 | http://localhost:5173/contact |
| 后台登录 | http://localhost:5173/admin/login |
| 管理后台 | http://localhost:5173/admin |

**后台管理员**：`admin` / `123456`

## Architecture

### Backend: Spring Boot 2.7.18 + MyBatis-Plus

**Layered structure** (standard, no surprises):
- `entity/` — 10 JPA-less entities using MyBatis-Plus annotations (`@TableName`, `@TableId`). Lombok `@Data`.
- `mapper/` — Interfaces extending `BaseMapper<T>` (MyBatis-Plus provides CRUD with no XML needed).
- `service/` + `service/impl/` — Interfaces extend `IService<T>`, impls extend `ServiceImpl<M, T>`. Only `SysAdminService` and `CmsArticleService` add custom methods beyond the base.
- `controller/` — REST controllers returning `Result` (unified `{code, msg, data}` wrapper).

**Two controller groups**:
- **Public (no auth):** `HomeController`, `ArticleController`, `ProductController`, `CaseController`, `TeamController`, `ConfigController`, `MessageController`, `BannerController`
- **Admin (auth required):** `AdminController` — handles login + CRUD for all modules in one monolithic controller

**Auth & Security**:
- `SecurityConfig` — stateless sessions, CSRF disabled, CORS enabled. Whitelists `/api/home/**`, `/api/article/**`, etc. and `/api/admin/login`. All other `/api/admin/**` requires authentication.
- `JwtAuthenticationFilter` — reads `Authorization: Bearer <token>` header, validates via `JwtUtils`, sets `SecurityContextHolder` with admin ID.
- `JwtUtils` — HS256 JWT with configurable secret and expiration (in `application.yml`).
- `AdminUserDetails` — wraps `SysAdmin` entity, all accounts get `ROLE_ADMIN`.
- Password encoding: `BCryptPasswordEncoder`.

**Config classes**:
- `CorsConfig` — permissive CORS (all origins, methods, headers; credentials enabled).
- `MyBatisPlusConfig` — registers `PaginationInnerInterceptor` for MySQL.
- `WebMvcConfig` — maps `/upload/**` URL path to local file directory (`upload.path` in config).

**Key dependencies**: Spring Security, MyBatis-Plus 3.5.3.1, Hutool 5.8.23, jjwt 0.9.1, MySQL connector 5.1.49.

### Frontend: Vue 3 + Vite + Element Plus + Tailwind CSS

- `frontend/src/main.js` — app entry, installs Element Plus and Vue Router.
- `frontend/src/utils/request.js` — Axios instance with base URL `/api`, auto-attaches Bearer token, handles 403 by clearing token and redirecting to login, shows `ElMessage` on errors.
- `frontend/src/router/index.js` — two route groups:
  - **Public (`/`):** Home, About, ProductList/Detail, CaseList/Detail, NewsList/Detail, Team, Contact — lazy-loaded.
  - **Admin (`/admin`):** Login (no auth), Layout (requires auth via `meta.requiresAuth` + localStorage `admin_token` check), with children: Dashboard, BannerManage, CategoryManage, ArticleManage/Edit, ProductManage/Edit, CaseManage/Edit, TeamManage, ConfigManage, MessageManage, FileManage, AdminManage.
- `frontend/src/App.vue` — single `<router-view />`.
- `frontend/src/components/` — `FrontHeader.vue`, `FrontFooter.vue` for public pages.
- WangEditor (`@wangeditor/editor`) used for rich text content editing in admin pages.
- Tailwind CSS configured to scan `index.html` and `src/**/*.{vue,js}`.

### Database: 10 tables

| Table | Purpose |
|---|---|
| `sys_admin` | Admin users (BCrypt passwords) |
| `cms_banner` | Homepage carousel slides |
| `cms_category` | Article categories |
| `cms_article` | News/articles (rich HTML content) |
| `cms_product` | Products/solutions |
| `cms_case` | Success cases/portfolio |
| `cms_team` | Team members |
| `sys_config` | Key-value site config (company name, contact, copyright, etc.) |
| `cms_message` | Contact form submissions |
| `sys_file` | Uploaded file records |

All content tables use a `status` (1=published, 0=draft) and `sort` field for ordering. The `HomeController.data()` endpoint aggregates banners + top 6 products, cases, and articles for the homepage.

### File Upload

- Stored locally at `upload.path` (default: `./src/main/resources/static/upload/`).
- Files served via `/upload/**` static resource mapping.
- Admin file upload endpoint: `POST /api/admin/file/upload`.

## Key Conventions

- All API responses use `Result` wrapper: `Result.success(data)`, `Result.error(msg)`, `Result.error(code, msg)`.
- MyBatis-Plus `LambdaQueryWrapper` used throughout for type-safe queries (no magic strings for column names).
- Frontend admin auth: JWT token stored in `localStorage` as `admin_token`, passed via `Authorization: Bearer` header.
- Entity ↔ DB mapping: camelCase in Java, snake_case in MySQL (auto-mapped by MyBatis-Plus `map-underscore-to-camel-case: true`).
- Content tables use `status` column: 1 = published/visible on frontend, 0 = draft/hidden.
