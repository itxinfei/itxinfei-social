# Xinfei Dating (itxinfei-social)

[中文](README.md) · English

A stranger-social platform you host yourself: matching, circles, short video, IM, membership and content moderation, with open-source IM and audio/video instead of per-connection licensing fees.

## Highlights

- **Card matching** — swipe left to skip, right to like, plus a super-like; a mutual like raises "It's a Match!"
- **Instant messaging** — self-hosted WuKongIM long connections, so the connection limit is your own machine; LiveKit SFU is in place, 1v1 calling is on the P3 list
- **Recommendation** — a five-stage recall funnel with two-tower vector recall, layered with second-degree friends from Neo4j
- **Nearby people** — Elasticsearch geo recall within 500 km, measured under 50 ms
- **Content safety** — DFA dictionary for text, publish-then-review for images and video, three-level grading, dictionary changes without a restart
- **Membership** — plans, payment orders and revenue statistics on one path
- **Short video** — vertical feed with the same gestures as the mainstream apps
- **One codebase, 13 targets** — H5, app, mini programs per platform, HarmonyOS, quick app

## Tech stack

| Area | Choice |
| --- | --- |
| Backend | Spring Boot 4.0.10 + JDK 25 + Spring Cloud 2025.1.5 (`jakarta.*`, no javax shim) |
| Microservices | Spring Cloud Alibaba 2025.1, Nacos 3.0.0 for discovery only — configuration stays in each module's `application.yml` |
| Gateway | Spring Cloud Gateway (WebFlux); only 8090 is exposed — routing, rate limiting, CORS and internal tokens end here |
| Auth | Sa-Token 1.46.0 (Boot 4 starter, Redis session in `sso` only) plus a custom interceptor chain for business authorisation |
| Persistence | MyBatis-Plus 3.5.18.1 (Boot 4 starter) + MySQL 8.0 |
| Documents | MongoDB 7 via spring-data-mongodb for feeds, comments, messages and behaviour logs |
| Search | Elasticsearch 9.4.5 — geo queries for nearby people |
| Cache | Redis 8.10.3 + Spring Cache + Lettuce |
| Messaging | RocketMQ 5.3.1 (starter 2.3.6) |
| Object storage | MinIO (S3 compatible) |
| IM / RTC | WuKongIM (Apache-2.0, self-hosted WS) + LiveKit SFU (WebRTC) |
| Vectors | Qdrant, point id is the userId; falls back to plain recall if it is down |
| Frontend | Vue 3.5 + Element Plus 2.14 + ECharts 6 + TypeScript 6 + Vite 8 + Pinia 4, uni-app for mobile |

## Docs

Architecture, security design, deployment (service ports, CI/CD, image versions), environment variables, quick start and roadmap are in the [Chinese README](README.md).

## License

Apache License 2.0 — see [LICENSE](LICENSE).
## Contact

Questions, bug reports, cooperation and commercial licensing — reach me directly:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞 · scan to follow
  <img src="docs/brand/wechat-qr.jpg" alt="Xinfei WeChat official account QR code" width="160">
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)