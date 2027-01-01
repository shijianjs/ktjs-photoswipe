package io.github.shijianjs.ktjs.photoswipe.core

import io.github.shijianjs.ktjs.photoswipe.slide.Content
import io.github.shijianjs.ktjs.photoswipe.slide.Slide
import io.github.shijianjs.ktjs.photoswipe.slide.ZoomLevel
import io.github.shijianjs.ktjs.photoswipe.ui.UIElementData
import kotlin.js.JsAny
import kotlin.js.unsafeCast
import web.keyboard.KeyboardEvent
import web.mouse.WheelEvent
import web.pointer.PointerEvent

/**
 * Typed event layer over upstream `PhotoSwipeEventsMap` (`core/eventable.d.ts`).
 *
 * Upstream dispatches `PhotoSwipeEvent<T>` instances with `type`, `defaultPrevented`,
 * `preventDefault()` and the event's detail fields assigned onto the same object. The [PhotoSwipeEvent]
 * hierarchy mirrors that shape, and [PhotoSwipeEventKeys] lists every event name with its payload
 * type, so `on(PhotoSwipeEventKeys.UiElementCreate) { event -> event.data }` is checked at compile
 * time.
 */

/** Base PhotoSwipe event object, upstream `PhotoSwipeEvent<T>`. */
external interface PhotoSwipeEvent {
    /** Event name. */
    val type: String

    /** Whether a listener called [preventDefault]. */
    var defaultPrevented: Boolean

    /** Marks the event as handled; many PhotoSwipe events check this before proceeding. */
    fun preventDefault()
}

/** Payload of `uiElementCreate`, upstream `{ data: UIElementData }`. */
external interface UiElementCreateEvent : PhotoSwipeEvent {
    /** Description of the element being created. */
    val data: UIElementData
}

/** Payload of the pointer-down / pointer-move / pointer-up events. */
external interface PointerEventDetail : PhotoSwipeEvent {
    /** The original DOM pointer event. */
    val originalEvent: PointerEvent
}

/** Payload of `pinchClose`. */
external interface PinchCloseEvent : PhotoSwipeEvent {
    /** Proposed backdrop opacity; call [PhotoSwipeEvent.preventDefault] to stop closing. */
    val bgOpacity: Double
}

/** Payload of `verticalDrag`. */
external interface VerticalDragEvent : PhotoSwipeEvent {
    /** Vertical drag distance in pixels. */
    val panY: Double
}

/** Payload of events whose only detail is `content`. */
external interface ContentEvent : PhotoSwipeEvent {
    /** The slide content. */
    val content: Content
}

/** Payload of `contentLoad` and `contentLoadImage`. */
external interface ContentLoadEvent : PhotoSwipeEvent {
    /** The slide content. */
    val content: Content

    /** Whether the content is being loaded lazily. */
    val isLazy: Boolean
}

/** Payload of `loadComplete`. */
external interface LoadCompleteEvent : PhotoSwipeEvent {
    /** The slide content. */
    val content: Content

    /** The slide the content belongs to. */
    val slide: Slide

    /** Whether loading ended in an error. */
    val isError: Boolean?
}

/** Payload of `contentResize`. */
external interface ContentResizeEvent : PhotoSwipeEvent {
    /** The slide content. */
    val content: Content

    /** New width. */
    val width: Double

    /** New height. */
    val height: Double
}

/** Payload of `imageSizeChange`. */
external interface ImageSizeChangeEvent : PhotoSwipeEvent {
    /** The slide content. */
    val content: Content

    /** New width. */
    val width: Double

    /** New height. */
    val height: Double

    /** The slide the content belongs to. */
    val slide: Slide
}

/** Payload of the click / tap action events. */
external interface ActionEvent : PhotoSwipeEvent {
    /** Coordinates of the interaction inside the viewport. */
    val point: Point

    /** The original DOM pointer event. */
    val originalEvent: PointerEvent
}

/** Payload of `keydown`. */
external interface KeydownEvent : PhotoSwipeEvent {
    /** The original keyboard event. */
    val originalEvent: KeyboardEvent
}

/** Payload of `moveMainScroll`. */
external interface MoveMainScrollEvent : PhotoSwipeEvent {
    /** Horizontal scroll offset. */
    val x: Double

    /** Whether the scroll is being dragged. */
    val dragging: Boolean
}

/** Payload of events whose only detail is `slide`. */
external interface SlideEvent : PhotoSwipeEvent {
    /** The slide. */
    val slide: Slide
}

/** Payload of `gettingData`. */
external interface GettingDataEvent : PhotoSwipeEvent {
    /** The slide, if it already exists. */
    val slide: Slide?

    /** Mutable normalised item data. */
    val data: SlideData

    /** Index of the item. */
    val index: Double
}

/** Payload of `beforeZoomTo`. */
external interface BeforeZoomToEvent : PhotoSwipeEvent {
    /** Requested zoom level. */
    val destZoomLevel: Double

    /** Zoom centre, or `null` for the viewport centre. */
    val centerPoint: Point?

    /** Transition duration, or [AnimationDurations.disabled]. */
    val transitionDuration: AnimationDuration?
}

/** Payload of `wheel`. */
external interface WheelEventDetail : PhotoSwipeEvent {
    /** The original wheel event. */
    val originalEvent: WheelEvent
}

/** Payload of `lazyLoadSlide`. */
external interface LazyLoadSlideEvent : PhotoSwipeEvent {
    /** Index of the slide being loaded. */
    val index: Double

    /** Normalised item data. */
    val itemData: SlideData
}

/** Payload of `zoomLevelsUpdate`. */
external interface ZoomLevelsUpdateEvent : PhotoSwipeEvent {
    /** The zoom levels being calculated. */
    val zoomLevels: ZoomLevel

    /** Normalised item data of the slide. */
    val slideData: SlideData
}

/** Payload of `numItems`. */
external interface NumItemsEvent : PhotoSwipeEvent {
    /** The data source, if any. */
    val dataSource: DataSource?

    /** Total number of slides. */
    val numItems: Double
}

/** Payload of `itemData`. */
external interface ItemDataEvent : PhotoSwipeEvent {
    /** Normalised item data. */
    val itemData: SlideData

    /** Index of the item. */
    val index: Double
}

/** Payload of `thumbBounds`. */
external interface ThumbBoundsEvent : PhotoSwipeEvent {
    /** Index of the thumbnail. */
    val index: Double

    /** Normalised item data. */
    val itemData: SlideData

    /** The core gallery instance. */
    val instance: PhotoSwipeCore
}

/** A typed event name carrying its payload type [E]. */
sealed class PhotoSwipeEventKey<E : PhotoSwipeEvent>(val name: String)

/** Every event upstream dispatches, with its exact payload type. */
object PhotoSwipeEventKeys {
    /** `uiRegister`: fired before UI elements are instantiated. */
    data object UiRegister : PhotoSwipeEventKey<PhotoSwipeEvent>("uiRegister")

    /** `uiElementCreate`: fired for each created UI element, with its [UIElementData]. */
    data object UiElementCreate : PhotoSwipeEventKey<UiElementCreateEvent>("uiElementCreate")

    /** `beforeOpen`. */
    data object BeforeOpen : PhotoSwipeEventKey<PhotoSwipeEvent>("beforeOpen")

    /** `firstUpdate`. */
    data object FirstUpdate : PhotoSwipeEventKey<PhotoSwipeEvent>("firstUpdate")

    /** `initialLayout`. */
    data object InitialLayout : PhotoSwipeEventKey<PhotoSwipeEvent>("initialLayout")

    /** `change`: the current slide changed. */
    data object Change : PhotoSwipeEventKey<PhotoSwipeEvent>("change")

    /** `afterInit`. */
    data object AfterInit : PhotoSwipeEventKey<PhotoSwipeEvent>("afterInit")

    /** `bindEvents`. */
    data object BindEvents : PhotoSwipeEventKey<PhotoSwipeEvent>("bindEvents")

    /** `openingAnimationStart`. */
    data object OpeningAnimationStart : PhotoSwipeEventKey<PhotoSwipeEvent>("openingAnimationStart")

    /** `openingAnimationEnd`. */
    data object OpeningAnimationEnd : PhotoSwipeEventKey<PhotoSwipeEvent>("openingAnimationEnd")

    /** `closingAnimationStart`. */
    data object ClosingAnimationStart : PhotoSwipeEventKey<PhotoSwipeEvent>("closingAnimationStart")

    /** `closingAnimationEnd`. */
    data object ClosingAnimationEnd : PhotoSwipeEventKey<PhotoSwipeEvent>("closingAnimationEnd")

    /** `close`. */
    data object Close : PhotoSwipeEventKey<PhotoSwipeEvent>("close")

    /** `destroy`. */
    data object Destroy : PhotoSwipeEventKey<PhotoSwipeEvent>("destroy")

    /** `pointerDown`. */
    data object PointerDown : PhotoSwipeEventKey<PointerEventDetail>("pointerDown")

    /** `pointerMove`. */
    data object PointerMove : PhotoSwipeEventKey<PointerEventDetail>("pointerMove")

    /** `pointerUp`. */
    data object PointerUp : PhotoSwipeEventKey<PointerEventDetail>("pointerUp")

    /** `pinchClose`. */
    data object PinchClose : PhotoSwipeEventKey<PinchCloseEvent>("pinchClose")

    /** `verticalDrag`. */
    data object VerticalDrag : PhotoSwipeEventKey<VerticalDragEvent>("verticalDrag")

    /** `contentInit`. */
    data object ContentInit : PhotoSwipeEventKey<ContentEvent>("contentInit")

    /** `contentLoad`. */
    data object ContentLoad : PhotoSwipeEventKey<ContentLoadEvent>("contentLoad")

    /** `contentLoadImage`. */
    data object ContentLoadImage : PhotoSwipeEventKey<ContentLoadEvent>("contentLoadImage")

    /** `loadComplete`. */
    data object LoadComplete : PhotoSwipeEventKey<LoadCompleteEvent>("loadComplete")

    /** `loadError`. */
    data object LoadError : PhotoSwipeEventKey<LoadCompleteEvent>("loadError")

    /** `contentResize`. */
    data object ContentResize : PhotoSwipeEventKey<ContentResizeEvent>("contentResize")

    /** `imageSizeChange`. */
    data object ImageSizeChange : PhotoSwipeEventKey<ImageSizeChangeEvent>("imageSizeChange")

    /** `contentLazyLoad`. */
    data object ContentLazyLoad : PhotoSwipeEventKey<ContentEvent>("contentLazyLoad")

    /** `contentAppend`. */
    data object ContentAppend : PhotoSwipeEventKey<ContentEvent>("contentAppend")

    /** `contentActivate`. */
    data object ContentActivate : PhotoSwipeEventKey<ContentEvent>("contentActivate")

    /** `contentDeactivate`. */
    data object ContentDeactivate : PhotoSwipeEventKey<ContentEvent>("contentDeactivate")

    /** `contentRemove`. */
    data object ContentRemove : PhotoSwipeEventKey<ContentEvent>("contentRemove")

    /** `contentDestroy`. */
    data object ContentDestroy : PhotoSwipeEventKey<ContentEvent>("contentDestroy")

    /** `imageClickAction`. */
    data object ImageClickAction : PhotoSwipeEventKey<ActionEvent>("imageClickAction")

    /** `bgClickAction`. */
    data object BgClickAction : PhotoSwipeEventKey<ActionEvent>("bgClickAction")

    /** `tapAction`. */
    data object TapAction : PhotoSwipeEventKey<ActionEvent>("tapAction")

    /** `doubleTapAction`. */
    data object DoubleTapAction : PhotoSwipeEventKey<ActionEvent>("doubleTapAction")

    /** `keydown`. */
    data object Keydown : PhotoSwipeEventKey<KeydownEvent>("keydown")

    /** `moveMainScroll`. */
    data object MoveMainScroll : PhotoSwipeEventKey<MoveMainScrollEvent>("moveMainScroll")

    /** `firstZoomPan`. */
    data object FirstZoomPan : PhotoSwipeEventKey<SlideEvent>("firstZoomPan")

    /** `gettingData`. */
    data object GettingData : PhotoSwipeEventKey<GettingDataEvent>("gettingData")

    /** `beforeResize`. */
    data object BeforeResize : PhotoSwipeEventKey<PhotoSwipeEvent>("beforeResize")

    /** `resize`. */
    data object Resize : PhotoSwipeEventKey<PhotoSwipeEvent>("resize")

    /** `viewportSize`. */
    data object ViewportSize : PhotoSwipeEventKey<PhotoSwipeEvent>("viewportSize")

    /** `updateScrollOffset`. */
    data object UpdateScrollOffset : PhotoSwipeEventKey<PhotoSwipeEvent>("updateScrollOffset")

    /** `slideInit`. */
    data object SlideInit : PhotoSwipeEventKey<SlideEvent>("slideInit")

    /** `afterSetContent`. */
    data object AfterSetContent : PhotoSwipeEventKey<SlideEvent>("afterSetContent")

    /** `slideLoad`. */
    data object SlideLoad : PhotoSwipeEventKey<SlideEvent>("slideLoad")

    /** `appendHeavy`. */
    data object AppendHeavy : PhotoSwipeEventKey<SlideEvent>("appendHeavy")

    /** `appendHeavyContent`. */
    data object AppendHeavyContent : PhotoSwipeEventKey<SlideEvent>("appendHeavyContent")

    /** `slideActivate`. */
    data object SlideActivate : PhotoSwipeEventKey<SlideEvent>("slideActivate")

    /** `slideDeactivate`. */
    data object SlideDeactivate : PhotoSwipeEventKey<SlideEvent>("slideDeactivate")

    /** `slideDestroy`. */
    data object SlideDestroy : PhotoSwipeEventKey<SlideEvent>("slideDestroy")

    /** `beforeZoomTo`. */
    data object BeforeZoomTo : PhotoSwipeEventKey<BeforeZoomToEvent>("beforeZoomTo")

    /** `zoomPanUpdate`. */
    data object ZoomPanUpdate : PhotoSwipeEventKey<SlideEvent>("zoomPanUpdate")

    /** `initialZoomPan`. */
    data object InitialZoomPan : PhotoSwipeEventKey<SlideEvent>("initialZoomPan")

    /** `calcSlideSize`. */
    data object CalcSlideSize : PhotoSwipeEventKey<SlideEvent>("calcSlideSize")

    /** `resolutionChanged`. */
    data object ResolutionChanged : PhotoSwipeEventKey<PhotoSwipeEvent>("resolutionChanged")

    /** `wheel`. */
    data object Wheel : PhotoSwipeEventKey<WheelEventDetail>("wheel")

    /** `contentAppendImage`. */
    data object ContentAppendImage : PhotoSwipeEventKey<ContentEvent>("contentAppendImage")

    /** `lazyLoadSlide`. */
    data object LazyLoadSlide : PhotoSwipeEventKey<LazyLoadSlideEvent>("lazyLoadSlide")

    /** `lazyLoad`. */
    data object LazyLoad : PhotoSwipeEventKey<PhotoSwipeEvent>("lazyLoad")

    /** `calcBounds`. */
    data object CalcBounds : PhotoSwipeEventKey<SlideEvent>("calcBounds")

    /** `zoomLevelsUpdate`. */
    data object ZoomLevelsUpdate : PhotoSwipeEventKey<ZoomLevelsUpdateEvent>("zoomLevelsUpdate")

    /** `init` (legacy). */
    data object Init : PhotoSwipeEventKey<PhotoSwipeEvent>("init")

    /** `initialZoomIn` (legacy). */
    data object InitialZoomIn : PhotoSwipeEventKey<PhotoSwipeEvent>("initialZoomIn")

    /** `initialZoomOut` (legacy). */
    data object InitialZoomOut : PhotoSwipeEventKey<PhotoSwipeEvent>("initialZoomOut")

    /** `initialZoomInEnd` (legacy). */
    data object InitialZoomInEnd : PhotoSwipeEventKey<PhotoSwipeEvent>("initialZoomInEnd")

    /** `initialZoomOutEnd` (legacy). */
    data object InitialZoomOutEnd : PhotoSwipeEventKey<PhotoSwipeEvent>("initialZoomOutEnd")

    /** `numItems` (legacy). */
    data object NumItems : PhotoSwipeEventKey<NumItemsEvent>("numItems")

    /** `itemData` (legacy). */
    data object ItemData : PhotoSwipeEventKey<ItemDataEvent>("itemData")

    /** `thumbBounds` (legacy). */
    data object ThumbBounds : PhotoSwipeEventKey<ThumbBoundsEvent>("thumbBounds")
}

/** Handle returned by typed [on]; call [unsubscribe] to remove the listener. */
class PhotoSwipeEventSubscription internal constructor(private val dispose: () -> Unit) {
    /** Removes the listener from the instance it was registered on. */
    fun unsubscribe() = dispose()
}

/** Registers a typed listener on the core gallery. */
fun <E : PhotoSwipeEvent> PhotoSwipeCore.on(
    key: PhotoSwipeEventKey<E>,
    listener: (E) -> Unit,
): PhotoSwipeEventSubscription = registerTypedListener(
    { name, fn -> on(name, fn) },
    { name, fn -> off(name, fn) },
    key,
    listener,
)

/** Registers a typed listener on the lightbox. */
fun <E : PhotoSwipeEvent> PhotoSwipeLightbox.on(
    key: PhotoSwipeEventKey<E>,
    listener: (E) -> Unit,
): PhotoSwipeEventSubscription = registerTypedListener(
    { name, fn -> on(name, fn) },
    { name, fn -> off(name, fn) },
    key,
    listener,
)

/** Removes a subscription returned by [on]. */
fun PhotoSwipeCore.off(subscription: PhotoSwipeEventSubscription) = subscription.unsubscribe()

/** Removes a subscription returned by [on]. */
fun PhotoSwipeLightbox.off(subscription: PhotoSwipeEventSubscription) = subscription.unsubscribe()

private fun <E : PhotoSwipeEvent> registerTypedListener(
    on: (String, (JsAny) -> Unit) -> Unit,
    off: (String, (JsAny) -> Unit) -> Unit,
    key: PhotoSwipeEventKey<E>,
    listener: (E) -> Unit,
): PhotoSwipeEventSubscription {
    val wrapper: (JsAny) -> Unit = { listener(it.unsafeCast<E>()) }
    on(key.name, wrapper)
    return PhotoSwipeEventSubscription { off(key.name, wrapper) }
}
