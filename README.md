# blogArk · 个人博客系统（Servlet 实现）

一个不依赖 Spring 等框架、从零手写的 Java Web 个人博客。后端直接基于 Servlet + JDBC 实现，
用于理解 Servlet 容器、过滤器链、Session 会话管理、数据库连接池与前后端分离的数据交互；
前端为静态页面，通过 Vue 3 + Axios 以 JSON 与后端通信。

> Spring Boot 重构版本开发中。

## 技术栈

| 层次 | 技术 |
| --- | --- |
| Web 容器 | Tomcat 10.1（Servlet 6.0 / Jakarta EE 9+） |
| 后端 | Jakarta Servlet、JDBC |
| 数据库 | MySQL 8.0 |
| 连接池 | Druid |
| JSON | Jackson |
| 密码哈希 | jBCrypt（bcrypt，cost=10） |
| 前端 | HTML / CSS / Vue 3 / Axios |
| 构建 | Maven |

## 功能

### 已实现

- 用户登录 / 退出：基于 Session + Cookie，注销时 `invalidate()` 销毁会话
- 文章列表：`LEFT JOIN` 关联作者名，按发布时间倒序
- 文章发布：作者身份从 Session 获取，不接受前端传入的 `user_id`
- 用户注册：前后端一致的格式校验
- 当前登录用户查询
- 统一响应结构 `{code, msg, data}`，业务码与 HTTP 状态码一致（200/400/401/405/500）
- 过滤器：字符编码、登录校验（未登录返回 401 JSON 而非重定向）
- 密码安全：BCrypt 加盐哈希存储（cost=10）；登录时先按用户名查询，再在内存中比对哈希
- 防用户名枚举：用户不存在与密码错误返回同一条提示
### 规划中
- [ ] 列表分页与摘要字段
- [ ] 服务端关键词搜索
- [ ] 单元测试与 CI
- [ ] AI 增强：自动摘要、语义检索（RAG）、自动打标签

## 快速开始

### 环境要求

- JDK 17
- Maven 3.9+
- MySQL 8.0+
- Tomcat 10.1+

### 1. 初始化数据库

```bash
mysql -uroot -p < sql/schema.sql
```

### 2. 配置数据库连接

```bash
cp src/main/resources/druid.properties.example src/main/resources/druid.properties
```

然后编辑 `druid.properties`，填入本机的数据库地址、用户名和密码。

### 3. 构建与部署

```bash
mvn clean package
```

把 `target/blogark-1.0-SNAPSHOT.war` 部署到 Tomcat；或在 IDEA 中配置 Tomcat，
部署 `blogark:war exploded`。

### 4. 访问

```
http://localhost:8080/blogark/home-page.html
```

演示账号：`admin / 123456`

## 项目结构

```
src/main/java/com/youlinaixu/blogark
├── controller/   6 个 Servlet：接收请求、调用业务层、输出响应
├── service/      业务规则与参数校验
├── dao/          SQL 执行与结果集映射
├── entity/       User、Article、Result
├── util/         DruidUtils（连接池）、JsonUtils（Jackson 封装）
└── filter/       EncodingFilter、LoginCheckFilter
```

## 接口

| 方法 | 路径 | 说明 | 需登录 |
| --- | --- | --- | --- |
| POST | `/api/login` | 用户登录 | 否 |
| POST | `/api/register` | 用户注册 | 否 |
| POST | `/api/logout` | 退出登录 | 否 |
| GET | `/api/me` | 获取当前登录用户 | 是 |
| GET | `/api/articles` | 文章列表 | 是 |
| POST | `/api/new-article` | 发布文章 | 是 |

所有接口返回 `{ "code": 200, "msg": "ok", "data": ... }`。

## 数据库设计

- `user`：`id`、`username`（唯一）、`password`、`email`（唯一）
- `article`：`id`、`title`、`content`、`create_time`、`user_id`
  外键 `fk_article_user_id` → `user.id`

完整建表语句见 [`sql/schema.sql`](sql/schema.sql)。

## 设计说明

- **为什么用 Filter 统一校验登录**：登录校验与具体业务无关，放在过滤器里可以
  一次覆盖所有需要登录的接口，不必在每个 Servlet 中重复判断。
- **为什么未登录返回 401 而不是 302 重定向**：前端使用 Axios 判断状态码，
  若返回重定向，前端最终会收到 200 + HTML，无法区分"成功"与"被拦截"。
- **为什么用 web.xml 声明过滤器**：注解方式无法保证多个过滤器的执行顺序，
  而 web.xml 的声明顺序是确定的。

## 踩坑记录

- **LocalDateTime 序列化失败**：Jackson 默认不支持 Java 8 时间类型，需引入
  `jackson-datatype-jsr310` 并注册模块；本项目选择在 DAO 层就把时间格式化为字符串，
  避免额外依赖。
- **过滤器静默失效**：`web.xml` 中的 `url-pattern` 与 `@WebServlet` 路径不一致
  （少一个连字符），导致该接口没有被过滤器覆盖，而现象上因 Servlet 内部还有一次
  会话判断而"看起来正常"，极难发现。