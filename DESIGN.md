# 心飞家政（itxinfei-social）设计语言基线

> 真源：本文件是 itxinfei-social 全部前端的唯一设计口径。颜色、字号、间距、圆角、阴影、动效、图标、组件接线八条线在此定死；各端令牌只能映射到本文件，禁止各端自造色值与尺度。
>
> 适用范围：管理端 `itxinfei-social-admin`、移动端 `itxinfei-social-app`（uni-app）。
> 修订顺序：先改本文件 → 再改令牌文件 → 再改页面。反过来做视为违规。

## 1. 设计原则

- **60 / 30 / 10**：中性基底 60%，结构与文字 30%，品牌粉 ≤10%；高饱和色只做点缀，不铺大面积底、不承载正文。
- **一屏一个主操作**：同类元素同一形态、同一位置；不堆渐变、毛玻璃、彩色竖条、卡片套卡片。
- **层级靠字号 + 字重 + 行高三件套**，不靠同字号堆对比；辅助信息只降一级灰度。
- **反馈即时**：pointer-down 即响应；加载用骨架屏，失败给可见文案 + 重试。

## 2. 令牌

### 2.1 令牌文件位置（现状）

| 端 | 现状 | 目标位置 |
|---|---|---|
| `itxinfei-social-admin` | 只有 `src/style.css` 一个全局样式文件，**无令牌层** | 新建 `src/styles/tokens.css`，在 `src/main.ts` 中 import |
| `itxinfei-social-app` | 无令牌层，页面内散写色值 | 新建 `src/styles/tokens.scss`，在 `App.vue` 与 `uni.scss` 引入 |

> 本文件 §2.2 起为令牌取值口径；令牌文件按此建好后，页面里只准出现 `var(--xxx)`。
> 建好之前，**新页面一律不写 hex**——先补令牌，再写页面。

### 2.2 品牌色

现有代码实测主色为玫瑰粉 `#FE3C72`（`itxinfei-social-admin` 与 `itxinfei-social-app` 均出现，为当前事实值）。

| 令牌 | 值 | 用途 | 备注 |
|---|---|---|---|
| `--brand` | `#FE3C72` | 主按钮、选中态、主链接 | 白字对比度 3.44:1，仅可用于 ≥16px/600 的文字或纯图形 |
| `--brand-strong` | `#D62B5E` | 正文级品牌文字、小字号按钮底 | 白字 4.80:1，达 WCAG AA（派生值，按对比度计算得出，非现有代码值） |
| `--brand-hover` | `#FF5C88` | 悬停 | 浅一档 |
| `--brand-active` | `#E12A5F` | 按压 | 深一档 |
| `--brand-tint` | `#FFEEF3` | 选中底、图标底、标签底 | 不用于大段文字 |

> 禁止把 `--brand` 直接铺成页面大底；大面积品牌色只允许出现在登录页 hero。

### 2.3 中性色

| 令牌 | 值 | 用途 |
|---|---|---|
| `--text-title` | `#1D2129` | 标题 |
| `--text-body` | `#4E5969` | 正文 |
| `--text-caption` | `#86909C` | 辅助文字（白底 4.6:1） |
| `--text-placeholder` | `#A9AEB8` | 占位符，仅输入框内 |
| `--surface-page` | `#F7F8FA` | 页面背景 |
| `--surface-card` | `#FFFFFF` | 卡片、浮层 |
| `--line` | `#E5E6EB` | 描边、分割线 |
| `--fill-hover` | `#F2F3F5` | 悬停底、禁用底 |

### 2.4 语义色

状态含义全站唯一：**待处理 = warning / 进行中 = brand / 已完成 = success / 异常 = danger**。

| 令牌 | 值 |
|---|---|
| `--state-success` | `#00B42A` |
| `--state-warning` | `#FF7D00` |
| `--state-danger` | `#F53F3F` |
| `--state-info` | `#4E5969` |

### 2.5 字号、间距、圆角、阴影

- 字号：`28 / 24 / 20 / 16 / 14 / 13 / 12`（px）；移动端 rpx 同倍率 ×2。正文不小于 12px / 24rpx。
- 字族：`"PingFang SC","Microsoft YaHei",system-ui,-apple-system,sans-serif`；数字 `font-variant-numeric: tabular-nums`。
- 间距阶梯只有 6 档：`4 / 8 / 12 / 16 / 24 / 32`。页面内边距 16，卡片间距 12，卡片内边距 16。
- 圆角：标签 4、输入与按钮 6、卡片 12、胶囊 999。禁止所有元素同一圆角。
- 阴影：`--shadow-card: 0 1px 2px rgba(16,24,40,.06)`；`--shadow-float: 0 8px 24px -12px rgba(16,24,40,.18)`。常驻卡片与浮层二选一，不叠加。

## 3. 组件库接线

- 管理端用 Element Plus 2.14.9：主色只改 `--el-color-primary` 系列，指向 `var(--brand)`；其余 `--el-*` 按需映射，**不在页面里覆盖组件内部类**。
- 移动端 uni-app：`uni.scss` 只放 uni 内置组件变量，业务色一律走 `var(--brand)` 等自定义属性。
- 禁止在业务页面新增 `:deep()` 穿透、禁止 `!important`；组件不满足需求就在项目内包一层。

## 4. 各端映射

| 端 | 技术栈（实测） | 令牌位置（目标） | 接线要求 |
|---|---|---|---|
| `itxinfei-social-admin` | Vue 3.5.46 / Element Plus 2.14.9 / Pinia 4.1.0 / Vite 8.4.1 / TS ~6.0.3 | `src/styles/tokens.css` | `main.ts` 中在 Element Plus 样式之后 import |
| `itxinfei-social-app` | uni-app / Vue ^3.5.44 / Pinia ^4.1.0 / Vite 5.2.8 | `src/styles/tokens.scss` | `App.vue` 全局引入，页面只用 var() |

## 5. 禁止清单

渐变文字、紫蓝渐变按钮、毛玻璃滥用、emoji 当图标、假状态徽章与闪烁小圆点、卡片套卡片超两层、左侧彩色竖条强调、所有元素同一圆角、编造数据冒充真实、模板内联 `style="..."`、`:deep()` 穿透压组件、`!important`、页面裸 hex、标尺外散值（5px / 18px / 22px 这类）。

## 6. 验收门禁

- 样式守卫：本次新增代码裸色、裸 px 散值、`!important` 为 0；存量只改当前屏，不顺手全局重构。
- 布局门禁：1280 / 1366 / 1440 / 1920 四档宽度下 `document.body.scrollWidth <= window.innerWidth`；移动端 375 / 390 单列不挤。
- 五态齐全：空态、加载态、错误态、超长文本、超多数据。
- 截图自查：桌面与手机宽度各一张，看过再交付。

## 7. 待办

1. 建 `itxinfei-social-admin/src/styles/tokens.css` 与 `itxinfei-social-app/src/styles/tokens.scss`，值取本文件 §2。
2. Element Plus 主色改走 `--el-color-primary: var(--brand-strong)`（用 AA 档，不用 `--brand`）。
3. 存量页面按「改一屏清一屏」收敛裸色，不做全局一次性替换。