---
sidebar_position: 3
title: API overview
---

# API overview

## Package layout

| Package | Contents |
| --- | --- |
| `io.github.shijianjs.ktjs.photoswipe` | `PhotoSwipeModule`, `PhotoSwipeLightboxModule`, `createPhotoSwipe`, `createPhotoSwipeLightbox`, `photoSwipeModuleLoader`, `PHOTOSWIPE_STYLESHEET` |
| `…photoswipe.core` | `PhotoSwipeLightbox`, `PhotoSwipeCore`, `PhotoSwipeBase`, `PhotoSwipeOptions`, `photoSwipeOptions` |
| `…photoswipe.core` | `SlideData`, `slideData`, `DataSource`, `ElementProvider`, `ActionType`, `ActionTypes`, `ActionFn`, `Point`, `Padding`, `Bounds`, `InnerRect`, `point`, `padding`, `bounds`, `innerRect` |
| `…photoswipe.core` | `PhotoSwipeEventKeys`, `PhotoSwipeEvent`, `PhotoSwipeFilters`, `PhotoSwipeFilters.*`, `core/Unions.kt` union factories |
| `…photoswipe.ui` | `UIElementData`, `uiElementData`, `UIElementMarkup`, `UIElementAppendTos`, `DefaultUIElements`, `UI`, `UIElement` |
| `…photoswipe.slide` | `Slide`, `Content`, `LoadState`, `ZoomLevel`, `PanBounds`, `Placeholder`, `ContentLoader` |
| `…photoswipe.mainScroll` | `MainScroll`, `ItemHolder`, `itemHolder` |
| `…photoswipe.gestures` | `Gestures`, `DragHandler`, `ZoomHandler`, `TapHandler` |
| `…photoswipe.keyboard` / `scrollWheel` / `opener` | `Keyboard`, `ScrollWheel`, `Opener` |
| `…photoswipe.util` | `Animations`, `CSSAnimation`, `SpringAnimation`, `cssAnimationProps`, `springAnimationProps` |

```mermaid
flowchart LR
    DEF["photoswipe / photoswipe/lightbox<br/>default-only exports"] --> OBJ["bound as external objects<br/>constructed through js(…) with a declared return type"]
    OBJ --> LB["createPhotoSwipeLightbox(photoSwipeOptions { … })"]
    LOADER["photoSwipeModuleLoader() → pswpModule"] --> LB
    LB --> INIT["init(): only then can it open"]
```

## Conventions this wrapper follows

- Both upstream modules have a *default-only* export, and Kotlin/JS compiles an `@JsModule` + `@JsName`
  declaration into a default import. The wrapper binds each sub-path as an external object
  (`import * as photoswipe from 'photoswipe'`) instead, and constructs through typed `js(…)` lambdas.
- A cast back to an `external class` type makes Kotlin/JS emit an `instanceof` against an identifier
  no module exports (`PhotoSwipeLightbox is not defined`); the shims avoid that by declaring the
  lambda's return type, not by casting.
- `PhotoSwipeCore` and `PhotoSwipeLightbox` repeat the members upstream inherits from
  `PhotoSwipeBase`: an `external` class cannot take declared members from an external interface.
  `PhotoSwipeBase` is still declared so the shared shape is documented in one place.
- Union inputs are opaque interfaces with same-name factories: `DataSource(items)` /
  `DataSource(gallery, items)`, `ElementProvider(selector | element | elements)`,
  `ActionType("zoom-or-close")`.
- Options are an `unsafeJso` builder: an unset field stays absent, which matters because upstream
  distinguishes “absent” from an explicit `null` for `dataSource` and `padding`.

## Typed events and filters

`on(PhotoSwipeEventKeys.Change) { ... }` and `addFilter(PhotoSwipeFilters.itemData) { data, index -> ... }`
check the payload and callback types at compile time; both work on `PhotoSwipeLightbox` and
`PhotoSwipeCore`. The returned subscription / handle unsubscribes the exact registered function:

```kotlin
lightbox.on(PhotoSwipeEventKeys.UiElementCreate) { event ->
    println(event.data.name)
}.unsubscribe()

val handle = lightbox.addFilter(PhotoSwipeFilters.numItems) { count, _ -> count * 2 }
lightbox.removeFilter(handle)
```

For custom UI elements, listen to `PhotoSwipeEventKeys.UiRegister` on the core gallery and call
`pswp.ui?.registerElement(uiElementData { name = "myButton"; onClick = UIElementClickMethods.close })`.

## Remaining `JsAny` boundaries

| Member | Kotlin type | Why |
| --- | --- | --- |
| `preload` | `Array<Double>?` | upstream tuple `[number, number]`, a plain array in JavaScript |
| `on(name, listener)` / `applyFilters(name, vararg args)` | `(JsAny) -> Unit` / `vararg JsAny` | untyped entry points; prefer the typed key overloads |
| `SlideData.content`, `SlideData.extra`, `Content.extra` | `JsAny` | upstream `Record<string, any>` (custom content such as video) |

Each of these is recorded in `docs/development/technical-decisions.md`.
