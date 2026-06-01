# 传统服装租赁管理系统

基于 Spring Boot 的传统服装租赁管理系统，包含后台管理端、前台展示/用户端以及数据库脚本。

## 项目简介

本项目用于传统服装租赁业务管理，支持服装分类、服装信息、租赁订单、归还信息、库存管理、用户地址、购物车、论坛资讯等功能模块。

## 技术栈

- 后端：Spring Boot、MyBatis-Plus
- 前端：Vue / UniApp
- 数据库：MySQL
- 构建工具：Maven

## 目录结构

```text
fuzhuang6cap3d04/
├── db/                         # 数据库脚本
├── src/main/java/com.yb/        # 后端 Java 源码
├── src/main/resources/admin/    # 后台管理端资源
├── src/main/resources/front/    # 前台用户端资源
├── pom.xml                      # Maven 配置
└── mvnw / mvnw.cmd              # Maven Wrapper
```

## 快速开始

1. 创建 MySQL 数据库并导入脚本：

   ```text
   db/fuzhuang6cap3d04.sql
   ```

2. 修改数据库连接配置。

3. 启动后端服务：

   ```bash
   ./mvnw spring-boot:run
   ```

4. 浏览器访问系统页面。

## 说明

首次运行前请确认本地 Java、Maven、MySQL 环境已正确安装，并根据实际数据库账号密码调整配置文件。
