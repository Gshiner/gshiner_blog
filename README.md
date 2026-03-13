# GShiner Blog

一个完整的 Vue 3 + Spring Boot 3 博客项目。

## 项目结构

```
gshiner_blog/
├── blog-frontend/     # Vue 3 前端项目
└── blog-backend/      # Spring Boot 3 后端项目
```

## 技术栈

### 前端
- Vue 3 + TypeScript
- Vite 构建工具
- Element Plus UI 组件库
- Pinia 状态管理
- Vue Router 4 路由
- Axios HTTP 请求
- Marked Markdown 渲染
- DOMPurify XSS 防护

### 后端
- Spring Boot 3.2.0
- Java 17
- MySQL 8
- MyBatis-Plus ORM
- JWT 认证
- Spring Security
- Lombok

## 功能特性

### MVP 功能
1. ✅ 文章列表/详情展示
2. ✅ 文章发布/编辑（Markdown编辑器）
3. ✅ 分类/标签管理
4. ✅ 用户登录/注册

### 前端功能
- 响应式布局设计
- Markdown 编辑器（编辑/预览/分屏模式）
- 文章列表展示
- 文章详情页（Markdown 渲染）
- 用户登录/注册
- JWT Token 认证

### 后端功能
- RESTful API 设计
- JWT 认证与授权
- 文章 CRUD 操作
- 分类管理
- 标签管理
- 用户认证

## 快速开始

### 环境要求
- Node.js 18+
- Java 17+
- Maven 3.8+
- MySQL 8.0+

### 1. 数据库初始化

```sql
-- 创建数据库
CREATE DATABASE blog_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 执行初始化脚本
source blog-backend/src/main/resources/db/schema.sql
```

### 2. 启动后端

```bash
cd blog-backend
mvn clean install
mvn spring-boot:run
```

后端服务将运行在 http://localhost:8080

### 3. 启动前端

```bash
cd blog-frontend
npm install
npm run dev
```

前端开发服务器将运行在 http://localhost:5173

### 4. 生产部署

```bash
# 前端构建
cd blog-frontend
npm run build

# 后端构建
cd blog-backend
mvn clean package -DskipTests
java -jar target/blog-backend-1.0.0.jar
```

## API 接口

### 认证接口
- `POST /api/auth/login` - 用户登录
- `POST /api/auth/register` - 用户注册

### 文章接口
- `GET /api/articles` - 获取文章列表（分页）
- `GET /api/articles/published` - 获取已发布文章
- `GET /api/articles/{id}` - 获取文章详情
- `POST /api/articles` - 创建文章（需认证）
- `PUT /api/articles/{id}` - 更新文章（需认证）
- `DELETE /api/articles/{id}` - 删除文章（需认证）

### 分类接口
- `GET /api/categories` - 获取分类列表
- `POST /api/categories` - 创建分类（需认证）
- `PUT /api/categories/{id}` - 更新分类（需认证）
- `DELETE /api/categories/{id}` - 删除分类（需认证）

### 标签接口
- `GET /api/tags` - 获取标签列表
- `POST /api/tags` - 创建标签（需认证）
- `DELETE /api/tags/{id}` - 删除标签（需认证）

## 项目文件统计

### 后端 (Java)
- Entity: 5 个 (User, Article, Category, Tag, ArticleTag)
- Mapper: 5 个
- Service: 7 个 (接口 + 实现)
- Controller: 4 个
- DTO: 6 个
- Security: 3 个 (JWT, Filter, UserDetails)
- Config: 2 个

### 前端 (Vue/TS)
- Views: 6 个 (Home, ArticleDetail, WriteArticle, Login, Register, Layout)
- Components: 2 个 (AppHeader, AppFooter)
- API 模块: 4 个
- Store: 1 个
- Types: 1 个

## 默认账号

- 用户名: admin
- 密码: admin

## 开发计划

- [ ] 文章搜索功能
- [ ] 评论系统
- [ ] 文章点赞/收藏
- [ ] 文件上传（图片/附件）
- [ ] 个人中心
- [ ] 后台管理面板

## License

MIT
