---
sidebar_position: 4
title: 演示页
---

# 演示页

演示页：[https://shijianjs.github.io/ktjs-photoswipe/demo/](https://shijianjs.github.io/ktjs-photoswipe/demo/)

演示页把五张来自 PhotoSwipe 官方示例（`photoswipe.com/getting-started`）的真实照片挂成一个真实的
PhotoSwipe 画廊：每个方块是一个 `<a>`，带本地缩略图，以及和本地大图一致的 `data-pswp-width` /
`data-pswp-height`；点击即以该索引打开灯箱。「从第一张打开」按钮直接调用 `loadAndOpen(0, …)`，
状态行跟随 `change` 事件，语言开关同时改写灯箱自身按钮的标题。

```mermaid
flowchart LR
  T["5 张官方示例照片（&lt;a&gt; + 本地缩略图）"] -->|"点击照片"| LB["PhotoSwipeLightbox"]
  BTN["从第一张打开"] -->|"loadAndOpen(0, …)"| LB
  LB --> GL["灯箱：按该索引显示幻灯片"]
  GL -->|"change 事件"| ST["页面上的状态行"]
  LANGS["语言开关"] --> GL
```

页面右上角的语言按钮在英文与简体中文之间切换，切换的是页面上全部可见文案（不只是页面标题）。

API 文档在 [https://shijianjs.github.io/ktjs-photoswipe/api/](https://shijianjs.github.io/ktjs-photoswipe/api/)，由 Dokka 从已发布模块生成。
