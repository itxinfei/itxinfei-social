<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI Dating · self-hosted stranger-social platform" width="100%"/></p>

<h1 align="center">ITXINFEI Dating</h1>

<p align="center">
  <b>A self-hosted stranger-social full stack: matching, circles, short video, IM, membership and content moderation in one platform</b><br/>
  11 runnable services + 1 API contract module; WuKongIM long connections and LiveKit audio/video use open-source components, so there is no per-connection licensing fee
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-social/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-social/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-social/demo/app/"><b>📱 User App</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-social/demo/censor/"><b>🛡 Review Console</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-social.pages.dev/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei-social.pages.dev/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei-social.pages.dev/demo/app/"><b>📱 User App</b></a> ·
  <a href="https://itxinfei-social.pages.dev/demo/censor/"><b>🛡 Review Console</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-social" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-social" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-social/releases">Releases</a>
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

<p align="center"><a href="README.md">简体中文</a> · <b>English</b></p>

<p align="center"><sub>Demo sites use static mock data and do not connect to a real backend. Entry access code is <code>itxinfei</code> (same on Cloudflare and GitHub Pages); the demo account <code>admin / 123456</code> is prefilled on every client login page — just click Sign in. Deploy the full backend locally following Quick start. GitHub Pages is the backup mirror.</sub></p>

---

## What is it

A self-hosted stranger-social platform you can run and own: card matching, circle feeds, short video, instant messaging, VIP membership and content moderation are collected into one engineering project. IM and audio/video use open-source self-hosted components (WuKongIM and LiveKit), so the connection limit is your own machine rather than a vendor bill.

The pain point is direct: commercial IM and RTC SDKs charge per connection and costs spiral at scale, while matching, content and relationships usually live in separate systems with mismatched data and review. This project brings the whole chain into one self-hosted codebase — zero per-connection licence fee and a single content-review entry point.

## Highlights

- **Card matching** — swipe left to skip, right to like, plus a super-like; a mutual like raises an "It's a Match!" celebration and creates the IM friendship in the same transaction.
- **Instant messaging** — self-hosted WuKongIM long connections; LiveKit SFU is in place, 1v1 calling is on the P3 list.
- **Recommendation** — a five-stage recall funnel with two-tower vector recall, layered with second-degree friends from Neo4j.
- **Nearby people** — Elasticsearch geo recall within 500 km, measured under 50 ms.
- **Content safety** — DFA dictionary for text, publish-then-review for images and video, three-level grading; the dictionary hot-reloads without a restart.
- **Membership** — plans, payment orders and revenue statistics on one path.
- **Short video** — vertical feed with the same gestures as mainstream apps.
- **One codebase, 13 targets** — H5, app, mini programs per platform, HarmonyOS and quick app.

## Key numbers

Product-level figures from the Chinese README (runtime/design targets, not benchmark data):

- **12** microservice modules in the README's deployment count; the root Maven reactor has **12** modules including the `itxinfei-social-api` contract library, i.e. **11** runnable Java services.
- **13** client targets from one uni-app codebase; **12** middleware containers (excluding the one-shot `minio-init` job); **6** core domain services (user / match / circle / video / message / pay).
- **5-layer** recommendation recall funnel, **64-dim** user embedding, geo recall **&lt;50 ms**, **¥0** IM/RTC per-connection licence fee.

Structure statistics measured from this repository (excluding `target/archive/node_modules`):

- **287** Java files, **35** controllers, **23** mappers, **11** `*Application` entry classes
- **23** deduplicated tables across 11 SQL files, **86** vue/tsx files, **36** `@Test` methods
- Environment: **JDK 25 / Maven 3.9+ / Node 24.16.0** (see `.nvmrc`)

## Clients

| Client | Tech | Responsibility |
| --- | --- | --- |
| **itxinfei-social-app** | uni-app + Vue 3.5 + Pinia + Sass | One codebase for H5, App, mini programs, HarmonyOS and quick app |
| **itxinfei-social-admin** | Vue 3.5 + TypeScript + Element Plus 2.14 + ECharts 6 + Vite 8 + Pinia | Operations console: users, content, video, review, VIP, orders, customer service |
| **Review console (demo)** | Static mock demo under `docs/demo/censor` | Standalone review workbench shown in the online demo; the real review UI lives in the admin console |

## Tech stack

| Area | Choice |
| --- | --- |
| Backend framework | Spring Boot 4.0.10 + JDK 25 + Spring Cloud 2025.1.5, `jakarta.*` namespace |
| Microservices | Spring Cloud Alibaba 2025.1.0.0; Nacos for discovery only — configuration stays in each module's `application.yml` |
| Gateway | Spring Cloud Gateway (WebFlux); only port 8090 is exposed — routing, rate limiting, CORS and internal tokens end here |
| Auth | Sa-Token 1.46.0 (Boot 4 starter, Redis session in `sso` only) plus a custom interceptor chain for business authorisation |
| Persistence | MyBatis-Plus 3.5.18.1 (Boot 4 starter) + MySQL; complex queries in XML, service calls via `@LoadBalanced` |
| Documents | MongoDB 7 via spring-data-mongodb for feeds, comments, messages and behaviour logs |
| Search | Elasticsearch for geo queries (nearby people) |
| Cache | Redis 8.10.3 + Spring Cache + Lettuce |
| Messaging | RocketMQ 5.x (starter 2.3.6) for feed/video async and recommendation scoring |
| Object storage | MinIO (S3 compatible) |
| IM / RTC | WuKongIM (Apache-2.0, self-hosted WS) + LiveKit SFU (WebRTC) |
| Vectors / Graph | Qdrant (point id = userId, degrades to plain recall) + Neo4j 5.x for second-degree friends |
| AI model | PyTorch two-tower model (shared weights + BPR loss + L2 normalisation), 64-dim embedding, `--mock` pipeline |
| Frontend | Vue 3.5 + Element Plus 2.14 + ECharts 6 + TypeScript 6 + Vite 8 + Pinia 4; uni-app for mobile |

## Content safety

Text, image and video links all pass through `ContentReviewService`; results are stored in `tb_review` and handled in the admin review workbench. Text uses the houbb/sensitive-word DFA engine with three grading levels (reject, mask, manual queue) and hot-reloadable dictionaries. See [内容安全](docs/diagrams/content-safety.png).

## Recommendation engine

A five-stage recall funnel combines two-tower vector recall (Qdrant), Neo4j second-degree friends and the original recall chain. The PyTorch training pipeline exports an ONNX embedding; Qdrant recall is disabled by default (`itxinfei-social.qdrant.enabled=false`) and degrades gracefully until vectors are loaded and the feature is grey-released. See [推荐引擎 5 层漏斗](docs/diagrams/recommend-funnel.png) and [双塔训练管线](docs/diagrams/recommend-twin-tower.png).

## Architecture and security

The gateway is the only external entry (8090); domain services use `X-Internal-Token` injected by the gateway/BFF and validated by `XInternalTokenInterceptor`. Two-layer rate limiting (gateway IP filter + `RiskControlService` user fixed window), BCrypt password hashing (strength 10), parameterised MyBatis queries, global Result DTO escaping and audit logging are documented in the Chinese README. See [系统架构](docs/diagrams/architecture.png).

## Deployment ports

| Service | Port | Role |
| --- | --- | --- |
| itxinfei-social-gateway | 8090 | External entry: routing, rate limit, CORS, internal token |
| itxinfei-social-sso | 18080 | Sa-Token authentication |
| itxinfei-social-server | 18081 | BFF orchestration, recommendation scoring, Qdrant/Neo4j |
| itxinfei-social-user-service | 18090 | User relationships |
| itxinfei-social-match-service | 18082 | Matching scoring |
| itxinfei-social-circle-service | 18084 | Circle feeds → RocketMQ |
| itxinfei-social-video-service | 18085 | Short video → RocketMQ |
| itxinfei-social-message-service | 18086 | WuKongIM / LiveKit tokens |
| itxinfei-social-pay-service | 18089 | VIP benefits |
| itxinfei-social-recommend | 18087 | MQ consumer + recommendation scoring (not via gateway) |
| itxinfei-social-elasticsearch | 18088 | ES geo search API (not via gateway) |

The `deploy/docker-compose.app.yml` is an internal dev/test orchestration; production should expose only 8090 and keep domain services on the container network. CI/CD runs on Gitea Actions (the Chinese README records the runner `container.sweep: false` pitfall and the deploy/ops workflow inputs).

## Quick start

```bash
# 1. Clone
git clone https://gitee.com/itxinfei/itxinfei-social.git && cd itxinfei-social

# 2. MySQL initialisation (auto-run on first container start; otherwise import in filename order)
mysql -u root -p --default-character-set=utf8mb4 -e "CREATE DATABASE IF NOT EXISTS itxinfei-social DEFAULT CHARSET utf8mb4;"
for f in deploy/mysql/init/*.sql; do mysql -u root -p --default-character-set=utf8mb4 itxinfei-social < "$f"; done

# 3. Backend one-click deploy (resolves git tag automatically)
bash deploy/manage.sh deploy all

# 4. Frontend
cd itxinfei-social-admin && npm run dev    # admin console http://localhost:5174
cd itxinfei-social-app && npm run dev:h5   # user H5 http://localhost:5173
```

Requirements: JDK 25, Maven 3.9+, Node 24.16.0 (see `.nvmrc`). Middleware, environment variables and troubleshooting are in the Chinese README.

## Screenshots

> Real screenshots of the bundled online demo (`docs/demo/`, static mock data, no real backend), captured from the running demo, unretouched.

<div align="center">
<img src="docs/screenshots/admin/01-dashboard.png" alt="Admin console · Dashboard" width="100%">
</div>

<p align="center"><sub>Admin console · Data dashboard</sub></p>

<div align="center">
<img src="docs/screenshots/admin/05-review.png" alt="Admin console · Content review" width="100%">
</div>

<p align="center"><sub>Admin console · Content review (A approve / R reject)</sub></p>

<div align="center">
<img src="docs/screenshots/app/02-match.png" alt="User app · Card matching" width="320">
</div>

<p align="center"><sub>User app · Swipe matching</sub></p>

<div align="center">
<img src="docs/screenshots/app/03-match-success.png" alt="User app · Match success" width="320">
</div>

<p align="center"><sub>User app · Mutual-like celebration</sub></p>

## Documentation

- [需求文档导航](docs/需求文档/00-需求文档导航总纲.md) — index and conflict-resolution log
- [需求文档](docs/需求文档/01-需求文档.md) — product features
- [技术约束](docs/需求文档/02-技术约束.md) — architecture rules and current violations
- [AGENTS.md](AGENTS.md) — rules for AI tools
- Database scripts: `deploy/mysql/init/` (full schema plus seed data, auto-executed on first container start)

The full Chinese README covers deployment, CI/CD, image versioning, environment variables, monitoring, contribution guide and roadmap.

## Roadmap

| Phase | Status | Content |
| --- | --- | --- |
| P1 Core social loop | Done | Matching · circles · short video · IM · VIP · content review |
| P2 Recommendation enhancement | In progress | Qdrant vector recall + Neo4j second-degree friends, switch-controlled with fallback |
| P3 Real-time audio/video | Not started | LiveKit SFU ready; 1v1 calling not yet integrated |
| P4 Operations growth | Not started | Campaigns · referral · dashboard enhancement · mini-program release |

## License

Apache-2.0, see [LICENSE](LICENSE). Attribution in [NOTICE](NOTICE); third-party component list in [THIRD-PARTY-NOTICES](THIRD-PARTY-NOTICES.md).

## Contact

Technical questions, bug reports, cooperation and commercial licensing:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- Personal homepage: [https://itxinfei.github.io](https://itxinfei.github.io) (scan to visit)
  <img src="docs/brand/wechat-qr.jpg" alt="ITXINFEI personal homepage QR code" width="160">
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)
