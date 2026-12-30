<p align="center"><img src="docs/brand/banner.png" alt="心飞交友 · ITXINFEI SOCIAL" width="100%"/></p>

<h1 align="center">心飞交友 · itxinfei-social</h1>

<p align="center">
  <b>自托管陌生人社交全栈平台：匹配 · 圈子 · 短视频 · IM · 会员 · 内容审核</b><br/>
  Spring Boot 4.0.10 · JDK 25 · Spring Cloud 2025.1.5 · Spring Cloud Alibaba 2025.1.0.0 · Nacos / Gateway / MyBatis-Plus / Redis / Elasticsearch · Apache-2.0
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei-social.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-social.pages.dev/demo/admin/"><b>🖥️ 后台演示</b></a> ·
  <a href="https://itxinfei-social.pages.dev/demo/app/"><b>📱 用户端</b></a> ·
  <a href="https://itxinfei-social.pages.dev/demo/censor/"><b>🛡️ 审核台</b></a>
</p>

<p align="center">
  <b>Cloudflare Pages</b>　
  <a href="https://itxinfei-social.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-social.pages.dev/demo/admin/"><b>🖥️ 后台演示</b></a> ·
  <a href="https://itxinfei-social.pages.dev/demo/app/"><b>📱 用户端</b></a> ·
  <a href="https://itxinfei-social.pages.dev/demo/censor/"><b>🛡️ 审核台</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-social" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-social" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-social/releases">版本发布</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-social/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-social/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-social/members"><img src="https://gitee.com/itxinfei/itxinfei-social/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img src="docs/badges/jdk.svg" alt="Java 25"/>
  <img src="docs/badges/spring-boot.svg" alt="Spring Boot 4.0.10"/>
  <img src="docs/badges/spring-cloud.svg" alt="Spring Cloud 2025.1.5"/>
  <img src="docs/badges/spring-cloud-alibaba.svg" alt="Spring Cloud Alibaba 2025.1.0.0"/>
  <img src="docs/badges/license.svg" alt="License Apache-2.0"/>
</p>

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>在线演示为静态 mock 数据，不对接真实后端；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），演示账号 <code>admin / 123456</code> 已预填，各端登录页直接点「登录」即可。完整后端需按「快速启动」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

> **⚠️ 先说清楚：克隆下来跑不起来是正常的**
>
> 本仓库只开放源码，不含建库脚本。数据库表结构与初始化数据随商业授权 / 私有化部署交付，克隆后启动连不上数据源属于预期现象，不是文件漏传。
>
> - **只想知道长什么样** → 点上面的演示地址，静态 mock 数据，不用装任何东西。
> - **要能真跑起来** → 拿预置虚拟机镜像（数据库、缓存、注册中心、消息队列全部配好，导入即用），或走私有化交付同时获取建库脚本。
> - **只想读代码、看架构** → 完全不受影响。
>
> 联系方式见文末。

## 60 秒看懂

心飞交友（itxinfei-social）是一个**自托管的陌生人社交全栈教学平台**，覆盖匹配、圈子、短视频、即时消息（IM）、会员付费与内容审核等场景。后端采用 Spring Cloud 微服务架构，拆分为 12 个 Maven 模块、11 个可启动服务；后台为 Vue 3 + Element Plus 工程，用户端为 UniApp 多端工程（H5 / App / 微信等小程序）。IM 长连接与音视频采用开源方案（WuKongIM、LiveKit，作为独立服务部署），不按连接数支付商业授权费。

| 维度 | 说明 |
| --- | --- |
| 定位 | 陌生人社交 / 交友全栈教学与二次开发骨架（匹配、圈子、短视频、IM、会员、审核） |
| 后端 | Spring Boot 4.0.10 + JDK 25 + Spring Cloud 2025.1.5 + SCA 2025.1.0.0，12 个模块、11 个启动服务 |
| 前端 | 后台 Vue 3.5.46 + Element Plus 2.14.9 + Pinia；用户端 UniApp（Vue 3.5.44）多端，Node 24.16.0 |
| 中间件 | Nacos、Gateway、MyBatis-Plus、MySQL、Redis、Elasticsearch；WuKongIM / LiveKit 独立部署 |
| 开源 | Apache-2.0，可自由使用、修改与商用（社交运营须自行落实合规责任） |

> **合规提示**：本仓为教学与技术演示，**不提供真实社交运营、实名核验、内容审核资质或支付通道**；UGC 社交场景的实名、内容安全、未成年人保护、个人信息保护与支付合规由运营方自行负责，详见「边界与限制」。

## 三条主线

1. **社交互动主线**：匹配服务 match（18082）、圈子服务 circle（18084）、短视频服务 video（18085）、消息服务 message（18086）与推荐服务 recommend（18087）共同支撑交友匹配、圈子动态、短视频与 IM 消息；IM 长连接对接独立部署的 WuKongIM，音视频可对接 LiveKit。
2. **平台治理主线**：后台前端 `itxinfei-social-admin` 与审核台演示 `docs/demo/censor` 支撑用户、内容、举报与审核管理；Elasticsearch 服务 es（18088）提供检索与内容检索能力，会员 / 付费业务由 pay-service（18089）承载（教学实现，不接真实资金）。
3. **基础支撑主线**：网关 gateway（8090）统一入口，SSO 单点登录 sso（18080）、用户服务 user（18090）、聚合服务 server（18081）与 API 契约模块 `itxinfei-social-api` 提供认证、用户与跨服务契约；Nacos 负责注册配置，Redis 缓存、MySQL 持久化。

## 关键数字

以下为 2026-12-19 对当前工作区的结构统计（非压测数据）：

- **后端结构**：根 POM 聚合 **12 个 Maven 模块**；约 **287 个 Java 文件**、**11 个启动类**（gateway、sso、user、match、circle、video、message、recommend、es、pay、server）、约 **35 个 Controller**、**23 个 Mapper**；`itxinfei-social-api` 为 API 契约模块（无启动类）。
- **版本基线**：Spring Boot **4.0.10**、JDK **25**、Spring Cloud **2025.1.5**、Spring Cloud Alibaba **2025.1.0.0**（根 POM 继承 `spring-boot-starter-parent`）。
- **服务端口（各服务 application.yml 实测）**：gateway **8090**、sso **18080**、server **18081**、match **18082**、circle **18084**、video **18085**、message **18086**、recommend **18087**、es **18088**、pay **18089**、user **18090**（18083 为预留空位，以实际配置为准）。
- **前端工程**：`itxinfei-social-admin`（package name `itxinfei-dating-admin`，Vue 3.5.46 + Element Plus 2.14.9 + Pinia 4.1.0 + vue-router 5.6.0 + ECharts 6.1.0 + axios 1.20.0，`dev=vite`、`build=vue-tsc -b && vite build`，含 Playwright 视觉测试）；`itxinfei-social-app`（package name `itxinfei-dating-app`，UniApp + Vue 3.5.44 + Pinia 4.1.0 + vue-i18n 11.4.16，支持 H5 / App / 微信 / 支付宝 / 抖音等多端，`dev:h5`、`build:h5`）；两个工程 `.nvmrc` 均为 **24.16.0**。
- **数据脚本**：`docs` 外的 SQL 共 **11 个**，主结构 `02-schema.sql` 约 **19 张表 / 218 条 INSERT**，另有 `03-agreement.sql`（协议）、`04-user-device.sql`、`05-sys-config.sql`、`seed_users.sql` 与增量脚本 `2026-11-08-unlimited-swipe-vip1.sql` 等；`01-init.sql`、`06-user-mobile-unique.sql` 等以建库 / 约束增量为主。
- **演示与素材**：`docs/demo/` 含 **admin / app / censor / assets** 四组静态演示；`docs/screenshots/` 共 **13 张**截图；`docs/paid/` 附商业交付方案（md + docx）；`docs/brand/banner.png` 为 Banner，`docs/brand/wechat-qr.jpg` 为公众号二维码，`docs/demo/assets/gate/qrcode.jpg` 为演示门禁二维码。
- **CI / 部署**：`.github/workflows/deploy-cf-pages.yml` 部署演示站到 GitHub Pages / Cloudflare Pages；后端编译验证见下。
- **编译验证**：2026-12-19 在本机 JDK 25 环境执行 `mvn -DskipTests compile` **EXIT=0**（12 个模块全量编译通过）。
- **许可**：Apache-2.0（见 [LICENSE](LICENSE)）。

> 命名说明：前端目录为 `itxinfei-social-admin` / `itxinfei-social-app`，但其 `package.json` 内 `name` 仍保留历史命名 `itxinfei-dating-admin` / `itxinfei-dating-app`；本 README 按仓库现状如实记录，未在本轮改动包名。

## 为什么选它

- **社交全链路覆盖**：匹配、圈子、短视频、IM、会员、审核、推荐与 SSO 均有对应微服务模块，适合学习陌生人社交产品的后端拆分。
- **前后端 + 多端齐全**：Vue 3 后台与 UniApp 用户端工程完整，用户端可一套代码构建 H5、App 与多家小程序，便于演示与二次开发。
- **开源 IM / 音视频方案**：WuKongIM 长连接与 LiveKit 音视频均采用开源组件独立部署，避免按连接数支付商业授权费（需自行评估部署与许可）。
- **现代技术基线**：Spring Boot 4.0.10 + JDK 25 + Spring Cloud 2025.1.5，前端 Vue 3.5 / Element Plus 2.14 / Pinia 4，Node 24.16.0。
- **演示与交付材料完整**：三端静态演示、13 张截图、商业交付方案与公众号素材齐备，便于产品演示与方案沟通。
- **可商用开源（受合规约束）**：Apache-2.0 允许商用，但社交 UGC 运营的实名、内容安全、隐私与支付合规由运营方承担。

## 界面预览

仓库自带截图位于 [docs/screenshots/](docs/screenshots/)（共 13 张，文件名以仓库实际文件为准），覆盖后台管理、用户端与审核台等界面。

在线静态演示（访问码 `itxinfei`，`admin / 123456`）：

- [后台演示（GitHub Pages）](https://itxinfei-social.pages.dev/demo/admin/) · [Cloudflare 镜像](https://itxinfei-social.pages.dev/demo/admin/)
- [用户端（GitHub Pages）](https://itxinfei-social.pages.dev/demo/app/) · [Cloudflare 镜像](https://itxinfei-social.pages.dev/demo/app/)
- [审核台（GitHub Pages）](https://itxinfei-social.pages.dev/demo/censor/) · [Cloudflare 镜像](https://itxinfei-social.pages.dev/demo/censor/)

> 在线演示为静态 mock，不连接真实后端、IM 或支付；完整功能以本地启动的微服务与前端工程为准。

## 系统架构

后端按社交领域拆分为 12 个 Maven 模块，前端为 Vue 3 后台与 UniApp 用户端，演示站为纯静态页面。

```text
itxinfei-social/
├── pom.xml                                  Boot 4.0.10 / JDK25 / SC 2025.1.5 / SCA 2025.1.0.0
├── itxinfei-social-gateway/                API 网关（8090）
├── itxinfei-social-sso/                     单点登录（18080）
├── itxinfei-social-user-service/            用户服务（18090）
├── itxinfei-social-match-service/           匹配服务（18082）
├── itxinfei-social-circle-service/          圈子服务（18084）
├── itxinfei-social-video-service/           短视频服务（18085）
├── itxinfei-social-message-service/         IM 消息服务（18086）
├── itxinfei-social-recommend/               推荐服务（18087）
├── itxinfei-social-elasticsearch/           检索 / 内容检索服务（18088）
├── itxinfei-social-pay-service/             会员 / 支付业务模块（18089，教学实现）
├── itxinfei-social-server/                  聚合 / 主服务（18081）
├── itxinfei-social-api/                     API 契约模块（无启动类）
├── itxinfei-social-admin/                   后台前端（package itxinfei-dating-admin，Vue3 + Element Plus）
├── itxinfei-social-app/                     用户端 UniApp（package itxinfei-dating-app，多端）
├── docs/                                    demo(admin/app/censor)、screenshots、paid、brand
└── .github/workflows/                       deploy-cf-pages.yml
```

- **请求链路**：客户端经 `gateway`（8090）统一入口，由 `sso`（18080）完成认证，再路由到 user、match、circle、video、message、recommend、es、pay 等服务；Nacos 负责注册与配置。
- **社交链路**：用户资料与匹配由 user / match 处理，圈子动态与短视频由 circle / video 承载，IM 消息经 message 服务对接独立部署的 WuKongIM，推荐由 recommend 提供，检索与审核检索由 elasticsearch 服务支撑。
- **会员与支付**：pay-service 承载会员 / 付费业务的教学实现（含无限滑动 VIP 等增量脚本），**不接真实支付渠道与资金**；生产需接入持牌支付通道并完善验签、幂等、对账与退款。
- **前端形态**：`itxinfei-social-admin` 为 Vite + Vue 3 后台（`npm run dev`），`itxinfei-social-app` 为 UniApp 多端工程（`npm run dev:h5` / `dev:mp-weixin` 等）；`docs/demo/` 为纯静态演示站，由 `deploy-cf-pages.yml` 部署。

## 技术栈

| 类别 | 选型（以根 POM 与各模块 pom.xml、前端 package.json 实际声明为准） |
| --- | --- |
| 后端框架 | Spring Boot **4.0.10**、JDK **25**、Spring Cloud **2025.1.5**、Spring Cloud Alibaba **2025.1.0.0** |
| 注册 / 网关 | Nacos、Spring Cloud Gateway、Spring Cloud 体系（服务调用与配置） |
| 持久层 / 缓存 / 搜索 | MyBatis-Plus、MySQL、Redis、Elasticsearch |
| IM / 音视频 | WuKongIM（开源长连接，独立部署）、LiveKit（开源音视频，独立部署）；非 Maven 内置依赖，对接方式以代码与部署文档为准 |
| 后台前端 | Vue **3.5.46**、Element Plus **2.14.9**、Pinia **4.1.0**、vue-router **5.6.0**、ECharts **6.1.0**、axios **1.20.0**、Vite，Node **24.16.0** |
| 用户端 | UniApp（Vue **3.5.44**）、Pinia **4.1.0**、vue-i18n **11.4.16**，支持 H5 / App / 微信 / 支付宝 / 抖音等多端，Node **24.16.0** |
| 演示与部署 | GitHub Pages + Cloudflare Pages、GitHub Actions（deploy-cf-pages.yml） |

## 快速启动

### 1. 准备中间件

按各服务配置准备 MySQL、Redis、Nacos、Elasticsearch；IM 与音视频如需完整联调，另行独立部署 WuKongIM 与 LiveKit（开源组件，许可与安全自行评估）。pay-service 为教学模块，默认不接真实支付渠道。

### 2. 初始化数据库

按编号顺序导入 `docs` 外的 SQL（具体目录以仓库实际为准）：`01-init.sql`（库 / 初始化）→ `02-schema.sql`（主结构与种子数据）→ `03-agreement.sql`（协议）→ `04-user-device.sql`（用户设备）→ `05-sys-config.sql`（系统配置）→ `06-user-mobile-unique.sql`（手机号唯一约束）→ `seed_users.sql`（演示用户）；增量脚本 `2026-11-08-unlimited-swipe-vip1.sql` 按版本追加。导入前请备份并核对字符集（建议 utf8mb4）。

### 3. 编译后端（JDK 25、Maven 3.9+）

```bash
mvn -f pom.xml -DskipTests compile
```

2026-12-19 本机 JDK 25 环境全量编译 **EXIT=0**。随后按「基础设施 → Nacos → gateway / sso → user / match / circle / video / message / recommend / es / pay / server」的顺序启动各启动类，端口参考「关键数字」实测表。

### 4. 启动前端（Node 24.16.0）

```bash
# 后台管理前端（itxinfei-social-admin，package name: itxinfei-dating-admin）
cd itxinfei-social-admin
npm install
npm run dev        # Vite 开发服务器，具体端口以 vite.config 输出为准

# 用户端 UniApp（itxinfei-social-app，package name: itxinfei-dating-app）
cd itxinfei-social-app
npm install
npm run dev:h5     # H5；小程序 / App 使用 dev:mp-weixin、dev:app 等脚本
```

两个工程均要求 Node **24.16.0**（见各自 `.nvmrc`）；`build:h5` 会先执行 `check:tabbar` 再构建，后台 `build` 会先 `vue-tsc -b` 类型检查。

### 5. 在线演示

访问 [GitHub Pages 演示站](https://itxinfei-social.pages.dev/) 或 [Cloudflare 镜像](https://itxinfei-social.pages.dev/)，输入访问码 `itxinfei`，使用 `admin / 123456` 查看后台、用户端与审核台静态演示；在线页面不连接真实后端、IM 或支付。

## 文档与资源

- [项目官网（GitHub Pages）](https://itxinfei-social.pages.dev/) · [Cloudflare 镜像](https://itxinfei-social.pages.dev/)
- [docs/demo/](docs/demo/)：admin / app / censor 静态演示站源码；[docs/screenshots/](docs/screenshots/)：13 张界面截图。
- [docs/paid/商业交付方案-social.md](docs/paid/商业交付方案-social.md) · [Word 版](docs/paid/商业交付方案-social.docx)。
- [README.en.md](README.en.md)：English README；[测试账号.md](测试账号.md)：演示账号说明；[_qa-功能测试报告-20261107.md](_qa-功能测试报告-20261107.md)：历史功能测试报告（仅供参考）。
- 工程规范：[CONTRIBUTING.md](CONTRIBUTING.md)、[AGENTS.md](AGENTS.md)、[CLAUDE.md](CLAUDE.md)、[SECURITY.md](SECURITY.md)、[CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md)、[CONVENTIONS.md](CONVENTIONS.md)、[CHANGELOG.md](CHANGELOG.md)、[DESIGN.md](DESIGN.md)、[THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md)。
- 仓库：[Gitee](https://gitee.com/itxinfei/itxinfei-social) · [GitHub](https://github.com/itxinfei/itxinfei-social) · [Releases](https://gitee.com/itxinfei/itxinfei-social/releases)。

## 上游来源与归属

本项目并非从零原创，包含源自以下公开项目的代码或设计元素（上游名称依据本地提交记录、包结构与代码特征核对）：

- **探花**：二次开发。该部分原始著作权归原作者所有，许可以其上游发布时附带的许可证为准（原始许可尚待核实，需人工确认后方可再许可）。

本仓 LICENSE 仅覆盖我方改写与新增的部分，不构成对上游代码的再许可。如需将上游部分用于闭源商用，请自行联系原作者取得授权；来源说明另见根目录 NOTICE。

## 边界与限制

- **教学 / 演示定位**：本仓用于学习社交全栈架构与二次开发，**不提供真实社交运营、实名核验、内容审核资质、IM 运营服务或支付通道**；`docs/demo/` 为静态 mock，不连接真实后端。
- **UGC 与内容安全合规**：陌生人社交包含圈子、短视频、IM 等 UGC 场景，运营方须依法落实用户实名认证、内容审核与违法有害信息处置、举报与封禁机制、未成年人保护、个人信息保护（个人信息保护法、网络安全法、数据安全法等）、隐私政策与用户协议，并完成相应备案 / 资质；仓库内协议 SQL 仅为演示数据，不构成法律文本。
- **社交安全风险**：陌生人交友存在诈骗、骚扰、色情、诱导消费等风险，生产运营需建设审核团队、风控策略、举报处置与应急机制；本项目不保证业务合规与运营安全。
- **IM / 音视频为第三方开源组件**：WuKongIM、LiveKit 需自行部署、评估版本许可、安全补丁与容量规划，本仓不内置其服务端，也不承担其运维与安全责任。
- **会员 / 支付为教学实现**：pay-service 与会员脚本不接真实资金、不提供清算或资金池；生产收费须接入持牌支付通道，完善验签、幂等、对账、退款、风控与加密存储。
- **配置与凭据**：Nacos、数据库、Redis、Elasticsearch 与第三方服务的示例配置仅用于开发演示，生产必须替换为自有地址、强密码与密钥管理，禁止把真实密钥提交到仓库。
- **无 SLA 承诺**：项目按 Apache-2.0 协议「原样」提供，不附带可用性、安全性或合规保证；任何商用与运营交付须先完成法律、资质与安全评估。

## 开源版与商业交付

- 本仓源码以 **Apache-2.0** 协议开源（见 [LICENSE](LICENSE)），可自由使用、修改与商用，但社交运营相关的内容安全、隐私与支付合规由使用方自行承担。
- 若需要在开源版基础上提供**社交系统定制开发、IM / 音视频部署、内容审核与风控方案、私有化部署或教学培训**，可参考商业交付方案：
  - [在线查看方案](docs/paid/商业交付方案-social.md)　·　[下载 Word 版](docs/paid/商业交付方案-social.docx)
  - 咨询与报价：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)（社交类项目请先说明运营场景与合规要求）

## 授权与联系

- 开源协议：[Apache-2.0](LICENSE)。
- 作者：心飞为你飞（itxinfei）。
- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub：[github.com/itxinfei](https://github.com/itxinfei)
- 微信公众号「心飞为你飞」：

<p align="center"><img src="docs/brand/wechat-qr.jpg" alt="心飞为你飞公众号" width="180"/></p>

## 常见问题（FAQ）

**1. 前端 package.json 里的名字为什么是 itxinfei-dating-*？**
前端目录已统一为 `itxinfei-social-admin` / `itxinfei-social-app`，但 `package.json` 的 `name` 仍保留历史命名 `itxinfei-dating-admin` / `itxinfei-dating-app`；本轮 README 仅按现状记录，未改动包名。如需统一包名，可另行评估依赖与锁文件影响后处理。

**2. WuKongIM 和 LiveKit 是内置的吗？**
不是。二者为独立开源服务，本仓通过对接方式使用（具体集成点以代码与部署文档为准）；完整 IM / 音视频联调需自行部署服务端并评估许可、安全与容量。

**3. 各服务端口是多少？**
dev 配置实测：gateway 8090、sso 18080、server 18081、match 18082、circle 18084、video 18085、message 18086、recommend 18087、es 18088、pay 18089、user 18090；如端口冲突可在对应 `application.yml` / Nacos 配置中调整。

**4. 数据库脚本按什么顺序导入？**
按 `01-init → 02-schema → 03-agreement → 04-user-device → 05-sys-config → 06-user-mobile-unique → seed_users` 顺序，增量 VIP 脚本按版本追加；导入前备份并使用 utf8mb4 字符集。

**5. 可以直接拿来运营陌生人社交 App 吗？**
技术上可作为二次开发骨架，但正式运营前必须自行落实实名、内容审核、未成年人保护、个人信息保护、隐私政策、备案资质与支付合规，并建设风控与客服处置能力；本项目不提供运营资质与合规背书。

**6. pay-service 能直接接微信 / 支付宝收款吗？**
当前为教学 / 业务模块，未内置真实支付渠道与资金清算；生产收款须接入持牌支付通道并实现验签、幂等、对账、退款、风控与敏感数据加密，且不得从事资金池或二清。

**7. 在线演示怎么进？**
访问 [GitHub Pages](https://itxinfei-social.pages.dev/) 或 [Cloudflare 镜像](https://itxinfei-social.pages.dev/)，输入访问码 `itxinfei`，使用 `admin / 123456` 查看后台、用户端与审核台静态演示；在线页面不连接真实后端。

**8. 如何编译验证后端？**
在仓库根目录执行 `mvn -DskipTests compile`，2026-12-19 本机 JDK 25 环境验证 EXIT=0；前端分别在 `itxinfei-social-admin`、`itxinfei-social-app` 下使用 Node 24.16.0 安装依赖后构建。

## 参与贡献

欢迎提交 Issue 与 Pull Request。提交前请阅读：

- [CONTRIBUTING.md](CONTRIBUTING.md)：贡献流程与提交规范；
- [AGENTS.md](AGENTS.md)：仓库结构与协作约定；
- [CLAUDE.md](CLAUDE.md)：AI 协作与构建约定；
- [SECURITY.md](SECURITY.md)：安全问题披露；
- [README.en.md](README.en.md)：English README。

所有仓库主分支统一为 `master`；提交邮箱使用 `itxinfei@gmail.com`。提交前请确保后端 `mvn -DskipTests compile` 通过、前端类型检查与构建通过，并避免提交 `target/`、`node_modules/` 等构建产物；涉及 UGC、IM、支付与隐私的改动须附带说明与测试，不得提交真实密钥或用户隐私数据。