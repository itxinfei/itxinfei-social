# 变更日志

本文件记录本仓库每个发行版本的主要变化，格式参照 [Keep a Changelog](https://keepachangelog.com/zh-CN/1.1.0/)，版本号遵循 [语义化版本](https://semver.org/lang/zh-CN/)。

## [未发布]

暂无待发布变更。

## [1.0.1] - 2026-12-25

### 新增

- 补齐开源协作基建：CODEOWNERS、dependabot、行为准则
- 新增项目级开发约束（技术栈锁定 / 模块端口 / 数据归属 / 鉴权链）

### 修复

- NOTICE 与推荐训练模块中的旧代号清理
- 部署件与代码中的旧代号清理（compose 项目名、库账号、ES 应用名）
- SCA 依赖版本对齐（httpcore5、httpclient5、commons-compress、poi、minio、guava、commons-io、commons-beanutils、commons-collections、httpclient），明文凭据改为环境变量注入

### 变更

- 全站字体改用免费可商用的思源黑体（Noto Sans SC），移除商业字体依赖
- 前端依赖去掉 `^` / `~` 范围，钉精确版本并同步 lockfile
- 构建配置增加 `.mvn/jvm.config`，抑制 Lombok 在 JDK 25 下的 Unsafe 弃用告警
- 文档旧版本号口径统一为 Spring Boot 4.0.10，官网文案同步

## [1.0.0] - 2026-12-21

首个开源正式版。自托管陌生人社交全栈平台，服务端与四端前端（后台 / 用户端 / 审核台 / 小程序）同仓交付。

### 能力范围

- 匹配与推荐：资料、照片、问卷、附近的人、喜欢/匹配链路
- 圈子：动态发布、评论、点赞、举报与审核
- 短视频：沉浸式播放、点赞/关注、分享
- IM：会话、消息推送（含厂商通道）
- 会员与订单：会员权益、支付回调对账
- 内容审核：公告富文本入库前白名单净化，管理端与审核台分权

### 技术栈

Spring Boot 4.0.10 · JDK 25 · Spring Cloud 2025.1.5 · Spring Cloud Alibaba 2025.1.0.0 · Nacos · Gateway · MyBatis-Plus · Redis · Elasticsearch · Vue 3 + Vite + uni-app
