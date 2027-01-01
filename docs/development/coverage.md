# API Coverage

## 来源与范围

- 来源：`photoswipe` 5.4.4（npm），installed `build/js/node_modules/photoswipe/dist/types/**/*.d.ts`
- 声明文件：`dist/types/{photoswipe,lightbox/lightbox,core/{base,eventable},slide/*,ui/*,main-scroll,gestures/*,keyboard,scroll-wheel,opener,util/{animations,css-animation,spring-animation}}.d.ts`
- 核对日期：2026-12-31
- 范围：`photoswipe` 5.4.4 对使用者可见的 API —— 两个入口类、它们继承的事件/过滤器层、
  选项、数据类型、联合类型，以及事件/过滤器负载引用的内部句柄类型。
- 不纳入统计：`util/*`、`gestures/*`、`slide/*` 中不能从两个包入口 import 的模块级工具函数；
  它们的类/接口只要出现在公开事件或属性签名里就已建模。

## 统计

| 状态 | 数量 |
|---|---:|
| 总计 | 24 |
| 已完成 | 22 |
| 明确不做 | 2 |
| 待完成 | 0 |

已完成组（实现见源码）：

1. 两个模块的外部绑定与构造（`PhotoSwipe.kt` 的 `PhotoSwipeModule` / `PhotoSwipeLightboxModule` 与
   `constructPhotoSwipe*`）
2. `createPhotoSwipe` / `createPhotoSwipeLightbox` 工厂
3. `photoSwipeModuleLoader()` 与 `PHOTOSWIPE_STYLESHEET` 常量
4. `PhotoSwipeOptions`（约 60 个字段）与 `photoSwipeOptions` 构造器（`core/Options.kt`）
5. `PhotoSwipeLightbox` 的方法面（`init`、`getClickedIndex`、`onThumbnailsClick`、`loadAndOpen`、
   `preload`、`destroy`、`pswp`）
6. `PhotoSwipeCore` 的导航、缩放、滚动、内容挂载与子模块属性（`core/PhotoSwipeCore.kt`）
7. 事件/过滤器层（`on`、`off`、`addFilter`、`removeFilter`、`applyFilters`、`dispatch`、
   `getNumItems`、`getItemData`、`createContentFromData`、`lazyLoadData`）
8. `SlideData` / `DataSource` / `ElementProvider` 与对应工厂（`core/Types.kt`）
9. `Point` / `Padding` / `Bounds` / `InnerRect` 与 `point` / `padding` / `bounds` / `innerRect` 构造器
10. `ActionType` / `ActionTypes` / `ActionFn`（`core/Types.kt`、`core/Unions.kt`）
11. 自定义 UI 元素：`UIElementData`、`UIElementMarkup`、`UIElementMarkupProps`、`UIElementClickAction`、
    `UIElementAppendTo`、`DefaultUIElements` 与 `UIElement` / `UI`（`ui/`）
12. 类型化事件：`PhotoSwipeEvent` 负载层级、`PhotoSwipeEventKeys`（全部 65 个事件）、
    `on(key)` 返回可取消订阅的 `PhotoSwipeEventSubscription`（`core/Events.kt`）
13. 类型化过滤器：`PhotoSwipeFilters`（15 项 `PhotoSwipeFiltersMap` 签名）、`addFilter(key)`、
    `removeFilter(handle)`、`applyFilter(key)`（`core/Filters.kt`）
14. `Slide` / `Content` / `LoadState` / `ZoomLevel` / `PanBounds` / `Axis` / `Placeholder` /
    `ContentLoader`（`slide/`）
15. `MainScroll` 与 `ItemHolder`，以及 `PhotoSwipeCore.setContent`（`mainScroll/MainScroll.kt`）
16. `Gestures`、`DragHandler`、`ZoomHandler`、`TapHandler`（`gestures/Gestures.kt`）
17. `Keyboard`、`ScrollWheel`、`Opener`（`keyboard/`、`scrollWheel/`、`opener/`）
18. `Animations`、`CSSAnimation`、`SpringAnimation`、`SharedAnimationProps`、`CssAnimationProps`、
    `SpringAnimationProps`（`util/Animations.kt`）
19. `mainClass` 主题说明与 demo 用法（`docs/development/technical-decisions.md` 第 16 节）
20. `openPromise`（`() -> Promise<JsAny>`）与 `getClickedIndexFn`（`(MouseEvent) -> Double`）
21. 视频/自定义幻灯片：`SlideData.type`、`SlideData.content`、`SlideData.isVideo` 与 `Content.extra`
22. 上游 5.4.4 声明对齐：联合类型 `AnimationDuration`、`ClickAction`、`ThumbSelector`、
    `ZoomLevelOption`、`PhotoSwipeModuleOption`、`PlaceholderSrc`、`StringOrDouble`、`AnimationProps`

## 明确不做

| 名称 | 排除理由 |
|---|---|
| `util/*`（`animations`、`css-animation`、`dom-events`、`spring-animation`、`spring-easer`、`util`、`viewport-size`） | 内部工具模块，不在 `package.json` 的 `exports` 里，外部无法 import；其中出现在公开属性签名里的类（`Animations`、`SpringAnimation`、`CSSAnimation`）已建模 |
| `core/eventable` 的 `_listeners` 字段 | 上游以下划线标记为私有实现细节，事件应通过 `on`/`off` 注册 |

## 验证依据

| 命令 | 结果 |
|---|---|
| `./gradlew :ktjs-photoswipe:compileKotlinJs` | 通过，无警告 |
| `./gradlew :ktjs-photoswipe:jsBrowserTest` | 12 个用例全部通过（Chromium） |
| `./gradlew :demo:jsBrowserDistribution` | 通过 |
| `./gradlew :demo:e2eTest` | 通过（Playwright，5 张官方照片加载、点击开灯箱、Escape 关闭、语言切换、无失败请求） |
| `./gradlew :docs:docusaurusBuild` | en 与 zh-Hans 均成功 |
