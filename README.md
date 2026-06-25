课程设计-校园兼职系统
<div align="center">

# 校园兼职系统

基于 Spring Boot + MyBatis Plus 开发的校园兼职信息管理平台，为学生和企业提供便捷的兼职招聘服务。

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.7-6DB33F?logo=spring-boot)](https://spring.io/projects/spring-boot)
[![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=java)](https://www.oracle.com/java/)
[![MyBatis Plus](https://img.shields.io/badge/MyBatis%20Plus-3.5.1-FF6600)](https://baomidou.com/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql)](https://www.mysql.com/)
[![JWT](https://img.shields.io/badge/JWT-0.11.5-000000?logo=json-web-tokens)](https://jwt.io/)

</div>

---

## 项目介绍

本项目是一个功能完善的校园兼职信息管理系统，采用 Spring Boot 后端框架开发，实现了学生、企业、管理员三种角色的权限管理。系统包含兼职信息发布、在线申请、面试管理、论坛交流、留言板等核心功能模块，为校园兼职市场提供高效的信息对接平台。

---

## 技术栈

### 后端技术

| 技术 | 版本 | 说明 |
|------|------|------|
| Spring Boot | 3.5.7 | 核心框架 |
| Spring Security | - | 安全认证框架 |
| MyBatis Plus | 3.5.1 | ORM 持久层框架 |
| MySQL | 8.0 | 关系型数据库 |
| JWT | 0.11.5 | Token 认证方案 |
| Lombok | 1.18.34 | 简化 Java 代码 |

### 开发工具

| 工具 | 说明 |
|------|------|
| Maven | 项目构建管理 |
| HBuilderX | 前端开发工具 |
| IntelliJ IDEA | 后端开发 IDE |

---

## 功能特性

### 学生端模块

- **用户注册/登录** - 学号注册，安全登录
- **个人信息管理** - 修改个人资料、头像、密码
- **兼职浏览** - 查看兼职列表、分类筛选
- **在线申请** - 投递简历、查看申请状态
- **面试管理** - 查看面试安排、面试结果
- **论坛交流** - 发布帖子、评论互动
- **留言板** - 在线留言反馈
- **新闻资讯** - 浏览公告新闻

### 企业端模块

- **企业注册** - 企业信息注册、营业执照上传
- **企业认证** - 等待管理员审核认证
- **兼职发布** - 发布兼职信息、编辑删除
- **简历管理** - 查看投递简历、筛选候选人
- **面试安排** - 发起面试邀请、记录结果
- **数据统计** - 查看招聘数据概览

### 管理员模块

- **用户管理** - 学生信息管理、企业信息管理
- **企业审核** - 审核企业资质认证
- **兼职审核** - 审核兼职信息发布
- **分类管理** - 兼职分类、新闻分类管理
- **论坛管理** - 帖子审核、违规处理
- **留言管理** - 查看回复用户留言
- **新闻管理** - 发布管理新闻公告
- **数据统计** - 系统数据可视化展示

---

## 系统架构

```
┌─────────────────────────────────────────────────────────────────┐
│                        校园兼职系统                               │
├─────────────────────────────────────────────────────────────────┤
│  ┌──────────┐  ┌──────────┐  ┌──────────┐                       │
│  │  学生端  │  │  企业端  │  │ 管理员端 │                       │
│  └─────┬────┘  └─────┬────┘  └─────┬────┘                       │
│        │             │             │                             │
│  ┌─────▼─────────────▼─────────────▼─────────────────────────┐ │
│  │                    Controller 层                           │ │
│  │  ┌─────────────┐ ┌─────────────┐ ┌─────────────────────┐  │ │
│  │  │AuthController│ │StudentController│ │CompanyController│  │ │
│  │  └─────────────┘ └─────────────┘ └─────────────────────┘  │ │
│  └──────────────────────────┬────────────────────────────────┘ │
│                             │                                   │
│  ┌──────────────────────────▼────────────────────────────────┐ │
│  │                     Service 层                            │ │
│  │  ┌─────────────┐ ┌─────────────┐ ┌─────────────────────┐ │ │
│  │  │AuthService  │ │JobService   │ │ApplicationService   │ │ │
│  │  └─────────────┘ └─────────────┘ └─────────────────────┘ │ │
│  └──────────────────────────┬────────────────────────────────┘ │
│                             │                                   │
│  ┌──────────────────────────▼────────────────────────────────┐ │
│  │                     Mapper 层 (MyBatis Plus)              │ │
│  │  ┌─────────────┐ ┌─────────────┐ ┌─────────────────────┐ │ │
│  │  │StudentMapper│ │CompanyMapper│ │JobMapper            │ │ │
│  │  └─────────────┘ └─────────────┘ └─────────────────────┘ │ │
│  └──────────────────────────┬────────────────────────────────┘ │
│                             │                                   │
│  ┌──────────────────────────▼────────────────────────────────┐ │
│  │                    MySQL 数据库                           │ │
│  │  ┌──────────────────────────────────────────────────────┐│ │
│  │  │  student | company | job | job_application | forum   ││ │
│  │  └──────────────────────────────────────────────────────┘│ │
│  └───────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────────┘
```

---

## 项目结构

```
campusparttime/
├── src/main/java/com/chaohu/campusparttime/
│   ├── config/                      # 配置类
│   │   ├── CustomUserDetails.java   # 用户详情封装
│   │   ├── MybatisPlusConfig.java   # MyBatis Plus 配置
│   │   ├── MybatisPlusMetaObjectHandler.java  # 自动填充
│   │   ├── SecurityConfig.java      # Spring Security 配置
│   │   └── WebMvcConfig.java        # Web MVC 配置
│   ├── controller/                  # 控制器层
│   │   ├── Admin/                   # 管理员控制器
│   │   │   ├── AdminController.java
│   │   │   ├── AdminDashboardController.java
│   │   │   ├── AdminJobController.java
│   │   │   ├── CompanyAuditController.java
│   │   │   ├── JobAuditController.java
│   │   │   └── ...
│   │   ├── Company/                 # 企业控制器
│   │   │   ├── CompanyController.java
│   │   │   ├── CompanyJobController.java
│   │   │   ├── ApplicationController.java
│   │   │   ├── InterviewController.java
│   │   │   └── ...
│   │   ├── Student/                 # 学生控制器
│   │   │   ├── DashboardController.java
│   │   │   ├── StudentJobController.java
│   │   │   ├── ForumController.java
│   │   │   ├── MessageBoardController.java
│   │   │   └── ...
│   │   └── AuthController.java      # 认证控制器
│   ├── dto/                         # 数据传输对象
│   │   ├── ApiResponse.java         # 统一响应封装
│   │   ├── LoginRequest.java        # 登录请求
│   │   ├── RegisterRequest.java     # 注册请求
│   │   ├── ApplyJobDTO.java         # 申请兼职 DTO
│   │   ├── dashBoarddto/            # 仪表盘 DTO
│   │   └── ...
│   ├── entity/                      # 实体类
│   │   ├── Student.java             # 学生实体
│   │   ├── Company.java             # 企业实体
│   │   ├── Admin.java               # 管理员实体
│   │   ├── Job.java                 # 兼职信息实体
│   │   ├── JobApplication.java      # 兼职申请实体
│   │   ├── Interview.java           # 面试实体
│   │   ├── ForumPost.java           # 论坛帖子实体
│   │   ├── MessageBoard.java        # 留言板实体
│   │   ├── News.java                # 新闻实体
│   │   └── ...
│   ├── mapper/                      # Mapper 接口
│   │   ├── StudentMapper.java
│   │   ├── CompanyMapper.java
│   │   ├── JobMapper.java
│   │   ├── ApplicationMapper.java
│   │   └── ...
│   ├── service/                     # 服务层
│   │   ├── impl/                    # 服务实现
│   │   ├── AuthService.java         # 认证服务
│   │   ├── StudentService.java      # 学生服务
│   │   ├── CompanyService.java      # 企业服务
│   │   ├── JobService.java          # 兼职服务
│   │   ├── ApplicationService.java  # 申请服务
│   │   └── ...
│   ├── util/                        # 工具类
│   │   ├── JwtUtil.java             # JWT 工具
│   │   ├── SecurityUtil.java        # 安全工具
│   │   ├── UserContext.java         # 用户上下文
│   │   └── IDGenerator.java         # ID 生成器
│   ├── exception/                   # 异常处理
│   │   ├── BusinessException.java   # 业务异常
│   │   ├── GlobalExceptionHandler.java  # 全局异常处理
│   │   └── UserContextException.java    # 用户上下文异常
│   └── CampusparttimeApplication.java   # 启动类
├── src/main/resources/
│   └── application.yml              # 配置文件
├── campus_parttime.sql              # 数据库脚本
├── pom.xml                          # Maven 配置
└── README.md                        # 项目说明
```

---

## 核心特性

### 安全认证

- **JWT Token 认证** - 无状态会话管理
- **Spring Security** - 权限控制、接口保护
- **密码加密** - BCrypt 安全存储
- **CORS 配置** - 跨域请求支持

### 数据持久化

- **MyBatis Plus** - 简化 CRUD 操作
- **自动填充** - 创建时间、更新时间自动处理
- **逻辑删除** - 数据安全删除
- **分页查询** - 高效分页支持

### 统一响应

- **ApiResponse 封装** - 统一返回格式
- **状态码规范** - 清晰的错误提示
- **异常处理** - 全局异常捕获

### 三端分离

- **学生端** - 兼职浏览、申请投递
- **企业端** - 职位发布、简历管理
- **管理员端** - 系统管理、数据统计

---

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 运行步骤

1. **克隆项目**
```bash
git clone https://github.com/your-repo/campusparttime.git
```

2. **导入数据库**
```bash
mysql -u root -p < campus_parttime.sql
```

3. **修改配置**
```yaml
# application.yml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/campus_parttime
    username: root
    password: your_password
```

4. **运行项目**
```bash
mvn spring-boot:run
```

5. **访问接口**
```
http://localhost:8080/api
```

---

## API 接口

### 认证模块

| 接口 | 方法 | 说明 |
|------|------|------|
| /api/auth/login | POST | 用户登录 |
| /api/auth/register | POST | 用户注册 |
| /api/auth/logout | POST | 用户登出 |
| /api/auth/change-password | POST | 修改密码 |

### 学生模块

| 接口 | 方法 | 说明 |
|------|------|------|
| /api/student/jobs | GET | 兼职列表 |
| /api/student/apply | POST | 申请兼职 |
| /api/student/applications | GET | 我的申请 |
| /api/student/profile | GET/PUT | 个人信息 |

### 企业模块

| 接口 | 方法 | 说明 |
|------|------|------|
| /api/company/jobs | GET/POST | 兼职管理 |
| /api/company/applications | GET | 收到的申请 |
| /api/company/interviews | POST | 安排面试 |

### 管理员模块

| 接口 | 方法 | 说明 |
|------|------|------|
| /api/admin/students | GET | 学生管理 |
| /api/admin/companies | GET | 企业管理 |
| /api/admin/audit/company | PUT | 企业审核 |
| /api/admin/audit/job | PUT | 兼职审核 |

---

## 许可证

本项目仅供学习交流使用。
