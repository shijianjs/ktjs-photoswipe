package io.github.shijianjs.ktjs.photoswipe.core

import io.github.shijianjs.ktjs.photoswipe.slide.ZoomLevel
import io.github.shijianjs.ktjs.photoswipe.util.CssAnimationProps
import io.github.shijianjs.ktjs.photoswipe.util.SpringAnimationProps
import kotlin.js.JsAny
import kotlin.js.unsafeCast
import web.pointer.PointerEvent

/**
 * Upstream union types that appear in options and event payloads.
 *
 * Each union is an opaque `external interface` with one factory per member, following the
 * `kotlin-wrappers` `web.http.BodyInit` pattern. The factories are no-op casts: the value handed to
 * JavaScript is already the exact primitive, string or function upstream expects.
 */

/** Upstream `string | number`, used by `Point.id`. */
external interface StringOrDouble

/** Wraps a string as a [StringOrDouble]. */
fun StringOrDouble(value: String): StringOrDouble = value.unsafeCast<StringOrDouble>()

/** Wraps a number as a [StringOrDouble]. */
fun StringOrDouble(value: Double): StringOrDouble = value.unsafeCast<StringOrDouble>()

/** Upstream `number | false`, used by the three animation duration options. */
external interface AnimationDuration

/** Sets an animation duration in milliseconds. */
fun AnimationDuration(milliseconds: Double): AnimationDuration = milliseconds.unsafeCast<AnimationDuration>()

/** Disables an animation. */
object AnimationDurations {
    /** Upstream `false`: skip the transition. */
    val disabled: AnimationDuration get() = false.unsafeCast<AnimationDuration>()
}

/** Upstream `ActionType | ActionFn | false`, used by the click action options. */
external interface ClickAction

/** Uses one of the built-in [ActionTypes] as a [ClickAction]. */
fun ClickAction(action: ActionType): ClickAction = action.unsafeCast<ClickAction>()

/** Uses a custom handler as a [ClickAction]. */
fun ClickAction(handler: ActionFn): ClickAction = handler.unsafeCast<ClickAction>()

/** Built-in click-action values. */
object ClickActions {
    /** Upstream `false`: ignore the click. */
    val disabled: ClickAction get() = false.unsafeCast<ClickAction>()
}

/** Upstream `string | false`, used by `thumbSelector`. */
external interface ThumbSelector

/** Uses a CSS selector to find the thumbnail inside a slide's element. */
fun ThumbSelector(selector: String): ThumbSelector = selector.unsafeCast<ThumbSelector>()

/** Built-in thumbnail-selector values. */
object ThumbSelectors {
    /** Upstream `false`: the slide element itself is the thumbnail. */
    val disabled: ThumbSelector get() = false.unsafeCast<ThumbSelector>()
}

/** Upstream `ZoomLevelOption`: `number | "fit" | "fill" | ((zoomLevelObject) => number)`. */
external interface ZoomLevelOption

/** Uses a fixed zoom level. */
fun ZoomLevelOption(zoomLevel: Double): ZoomLevelOption = zoomLevel.unsafeCast<ZoomLevelOption>()

/** Uses `"fit"` or `"fill"`; prefer the named constants in [ZoomLevelOptions]. */
fun ZoomLevelOption(keyword: String): ZoomLevelOption = keyword.unsafeCast<ZoomLevelOption>()

/** Computes the zoom level from the slide's [ZoomLevel] object. */
fun ZoomLevelOption(compute: (ZoomLevel) -> Double): ZoomLevelOption = compute.unsafeCast<ZoomLevelOption>()

/** Named zoom-level keywords. */
object ZoomLevelOptions {
    /** Fit the image inside the viewport. */
    val fit: ZoomLevelOption get() = ZoomLevelOption("fit")

    /** Fill the viewport, cropping if needed. */
    val fill: ZoomLevelOption get() = ZoomLevelOption("fill")
}

/**
 * Upstream `PhotoSwipeModule | Promise<PhotoSwipeModule> | (() => Promise<PhotoSwipeModule>)`,
 * where `PhotoSwipeModule` is `Type<PhotoSwipe> | { default: Type<PhotoSwipe> }`.
 */
external interface PhotoSwipeModuleOption

/** Hands over a constructor or a namespace object holding it. */
fun PhotoSwipeModuleOption(module: JsAny): PhotoSwipeModuleOption = module.unsafeCast<PhotoSwipeModuleOption>()

/** Hands over a promise resolving to the core module. */
fun PhotoSwipeModuleOption(promise: kotlin.js.Promise<JsAny>): PhotoSwipeModuleOption =
    promise.unsafeCast<PhotoSwipeModuleOption>()

/** Hands over a loader function resolving to the core module. */
fun PhotoSwipeModuleOption(loader: () -> kotlin.js.Promise<JsAny>): PhotoSwipeModuleOption =
    loader.unsafeCast<PhotoSwipeModuleOption>()

/** Upstream `AnimationProps`: `SpringAnimationProps | CssAnimationProps`. */
external interface AnimationProps

/** Wraps spring animation properties. */
fun AnimationProps(props: SpringAnimationProps): AnimationProps = props.unsafeCast<AnimationProps>()

/** Wraps CSS animation properties. */
fun AnimationProps(props: CssAnimationProps): AnimationProps = props.unsafeCast<AnimationProps>()

/** Upstream `ActionFn`: `(point: Point, originalEvent: PointerEvent) => void`. */
typealias ActionFn = (Point, PointerEvent) -> Unit
