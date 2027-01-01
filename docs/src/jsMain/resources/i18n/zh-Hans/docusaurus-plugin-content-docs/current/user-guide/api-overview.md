---
sidebar_position: 3
title: API 概览
---

# API 概览

## 包结构

| 包 | 内容 |
| --- | --- |
| `io.github.shijianjs.ktjs.photoswipe` | `PhotoSwipeModule`、`PhotoSwipeLightboxModule`、`createPhotoSwipe`、`createPhotoSwipeLightbox`、`photoSwipeModuleLoader`、`PHOTOSWIPE_STYLESHEET` |
| `…photoswipe.core` | `PhotoSwipeLightbox`、`PhotoSwipeCore`、`PhotoSwipeBase`、`PhotoSwipeOptions`、`photoSwipeOptions` |
| `…photoswipe.core` | `SlideData`、`slideData`、`DataSource`、`ElementProvider`、`ActionType`、`ActionTypes`、`ActionFn`、`Point`、`Padding`、`Bounds`、`InnerRect`、`point`、`padding`、`bounds`、`innerRect` |
| `…photoswipe.core` | `PhotoSwipeEventKeys`、`PhotoSwipeEvent`、`PhotoSwipeFilters` 与 `Unions.kt` 中的联合类型工厂 |
| `…photoswipe.ui` | `UIElementData`、`uiElementData`、`UIElementMarkup`、`UIElementAppendTos`、`DefaultUIElements`、`UI`、`UIElement` |
| `…photoswipe.slide` | `Slide`、`Content`、`LoadState`、`ZoomLevel`、`PanBounds`、`Placeholder`、`ContentLoader` |
| `…photoswipe.mainScroll` | `MainScroll`、`ItemHolder`、`itemHolder` |
| `…photoswipe.gestures` | `Gestures`、`DragHandler`、`ZoomHandler`、`TapHandler` |
| `…photoswipe.keyboard` / `scrollWheel` / `opener` | `Keyboard`、`ScrollWheel`、`Opener` |
| `…photoswipe.util` | `Animations`、`CSSAnimation`、`SpringAnimation`、`cssAnimationProps`、`springAnimationProps` |

```mermaid
flowchart LR
    DEF["photoswipe / photoswipe/lightbox<br/>只有 default 导出"] --> OBJ["绑成外部对象<br/>用声明了返回类型的 js(…) 构造"]
    OBJ --> LB["createPhotoSwipeLightbox(photoSwipeOptions { … })"]
    LOADER["photoSwipeModuleLoader() → pswpModule"] --> LB
    LB --> INIT["init()：此后才能打开"]
```

## 本 wrapper 的约定

- 上游两个模块都是**只有 default** 的导出，而 Kotlin/JS 会把 `@JsModule` + `@JsName` 声明编译成默认
  导入。wrapper 改为把每个子路径绑定成 external object（`import * as photoswipe from 'photoswipe'`），
  并用带类型的 `js(…)` lambda 构造实例。
- 把值转回 `external class` 类型会让 Kotlin/JS 生成对某个未导出标识符的 `instanceof`
  （运行时报 `PhotoSwipeLightbox is not defined`）；shim 通过声明 lambda 的返回类型而不是强转来避开它。
- `PhotoSwipeCore` 与 `PhotoSwipeLightbox` 重复了上游从 `PhotoSwipeBase` 继承的成员：`external` 类
  不能从 external interface 取声明成员。`PhotoSwipeBase` 仍然保留，用于把共享形状写在一处。
- 联合类型的入参是不透明接口 + 同名工厂：`DataSource(items)` / `DataSource(gallery, items)`、
  `ElementProvider(selector | element | elements)`、`ActionType("zoom-or-close")`。
- 选项用 `unsafeJso` 构造器：未设置的字段保持缺失 —— 这很重要，因为上游对 `dataSource`、`padding`
  区分「缺失」与显式 `null`。

## 类型化事件与过滤器

`on(PhotoSwipeEventKeys.Change) { ... }` 与 `addFilter(PhotoSwipeFilters.itemData) { data, index -> ... }`
在编译期检查负载与回调签名；`PhotoSwipeLightbox` 和 `PhotoSwipeCore` 均可用。返回值分别提供
`unsubscribe()` 和 `removeFilter(handle)`，移除的是最初注册的那个函数：

```kotlin
lightbox.on(PhotoSwipeEventKeys.UiElementCreate) { event ->
    println(event.data.name)
}.unsubscribe()

val handle = lightbox.addFilter(PhotoSwipeFilters.numItems) { count, _ -> count * 2 }
lightbox.removeFilter(handle)
```

自定义 UI 元素时监听核心画廊的 `PhotoSwipeEventKeys.UiRegister`，再调用
`pswp.ui?.registerElement(uiElementData { name = "myButton"; onClick = UIElementClickMethods.close })`。

## 仍然放宽的类型

| 成员 | Kotlin 类型 | 原因 |
| --- | --- | --- |
| `preload` | `Array<Double>?` | 上游是元组 `[number, number]`，运行时就是普通数组 |
| `on(name, listener)` / `applyFilters(name, vararg args)` | `(JsAny) -> Unit` / `vararg JsAny` | 未带键名的入口；优先用上面的类型化重载 |
| `SlideData.content`、`SlideData.extra`、`Content.extra` | `JsAny` | 上游是 `Record<string, any>`（视频等自定义内容） |

每一条都记在 `docs/development/technical-decisions.md`。
