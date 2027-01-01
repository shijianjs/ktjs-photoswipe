package io.github.shijianjs.ktjs.photoswipe.core

import io.github.shijianjs.ktjs.photoswipe.gestures.Gestures
import io.github.shijianjs.ktjs.photoswipe.keyboard.Keyboard
import io.github.shijianjs.ktjs.photoswipe.mainScroll.ItemHolder
import io.github.shijianjs.ktjs.photoswipe.mainScroll.MainScroll
import io.github.shijianjs.ktjs.photoswipe.opener.Opener
import io.github.shijianjs.ktjs.photoswipe.scrollWheel.ScrollWheel
import io.github.shijianjs.ktjs.photoswipe.slide.Content
import io.github.shijianjs.ktjs.photoswipe.slide.ContentLoader
import io.github.shijianjs.ktjs.photoswipe.slide.Slide
import io.github.shijianjs.ktjs.photoswipe.ui.UI
import io.github.shijianjs.ktjs.photoswipe.util.Animations
import kotlin.js.JsAny
import web.html.HTMLDivElement
import web.html.HTMLElement

/**
 * The core gallery, upstream `class PhotoSwipe`.
 *
 * Upstream's `PhotoSwipe extends PhotoSwipeBase extends Eventable`. An `external` class cannot inherit
 * declared members from an external interface, so the inherited data and event members are repeated
 * here — they are the same JavaScript methods, and `core/PhotoSwipeBase.kt` documents the shared
 * shape.
 */
external class PhotoSwipeCore {
    /** The options the gallery runs with, defaults filled in. */
    val options: PhotoSwipeOptions

    /** Current scroll offset of the gallery. */
    val offset: Point

    /** Viewport size of the gallery. */
    val viewportSize: Point

    /** Backdrop opacity. */
    val bgOpacity: Double

    /** Index of the current slide. */
    val currIndex: Double

    /** Index of the slide being navigated to. */
    val potentialIndex: Double

    /** Whether the gallery is open. */
    val isOpen: Boolean

    /** Whether the gallery is being destroyed. */
    val isDestroying: Boolean

    /** Whether the user is on a device with a mouse. */
    val hasMouse: Boolean

    /** Top bar element. */
    val topBar: HTMLDivElement?

    /** Root element of the gallery, once it is open. */
    val element: HTMLDivElement?

    /** Template element holding the root's children. */
    val template: HTMLDivElement?

    /** Container of the slide holders. */
    val container: HTMLDivElement?

    /** Horizontal scroll wrapper. */
    val scrollWrap: HTMLElement?

    /** The current slide. */
    val currSlide: Slide?

    /** Animation manager. */
    val animations: Animations

    /** Horizontal slide scroller. */
    val mainScroll: MainScroll

    /** Pointer gesture state. */
    val gestures: Gestures

    /** Opening and closing transitions. */
    val opener: Opener

    /** Keyboard handler. */
    val keyboard: Keyboard

    /** Lazy content loader. */
    val contentLoader: ContentLoader

    /** Mouse-wheel handler, created on open. */
    val scrollWheel: ScrollWheel?

    /** Backdrop element. */
    val bg: HTMLDivElement?

    /** UI controller, created on open. */
    val ui: UI?

    /** Total number of slides. */
    fun getNumItems(): Double

    /** Normalised item data of the slide at [index]. */
    fun getItemData(index: Double): SlideData

    /** Creates a [Content] object from [slideData] without opening the gallery. */
    fun createContentFromData(slideData: SlideData, index: Double): Content

    /** Loads [itemData] lazily by index. */
    fun lazyLoadData(itemData: SlideData, index: Double): Content

    /** Registers [listener] for the event named [name]. */
    fun on(name: String, listener: (JsAny) -> Unit)

    /** Removes a listener registered with [on]. */
    fun off(name: String, listener: (JsAny) -> Unit)

    /** Registers [fn] as a filter for [name]. */
    fun addFilter(name: String, fn: (JsAny) -> JsAny, priority: Double?)

    /** Removes a filter registered with [addFilter]. */
    fun removeFilter(name: String, fn: (JsAny) -> JsAny)

    /** Runs the filters of [name] over [args] and returns the first argument. */
    fun applyFilters(name: String, vararg args: JsAny): JsAny

    /** Dispatches the event named [name] with optional [details]. */
    fun dispatch(name: String, details: JsAny?): PhotoSwipeEvent

    /** Appends the heavy (image) part of the DOM; the lightbox calls this after opening. */
    fun appendHeavy()

    /** Initialises the gallery on the DOM it was prepared for. */
    fun init(): Boolean

    /** The looped index of [index] (`-1` is the last slide). */
    fun getLoopedIndex(index: Double): Double

    /** Goes to the slide at [index]. */
    fun goTo(index: Double)

    /** Goes to the next slide. */
    fun next()

    /** Goes to the previous slide. */
    fun prev()

    /** Zooms the current slide to [destZoomLevel]. */
    fun zoomTo(
        destZoomLevel: Double,
        centerPoint: Point?,
        transitionDuration: AnimationDuration?,
        ignoreBounds: Boolean?,
    )

    /** Toggles between the current and the initial zoom level. */
    fun toggleZoom()

    /** Starts the closing transition; the gallery destroys itself when it ends. */
    fun close()

    /** Closes instantly, unbinds events and removes the elements from the DOM. */
    fun destroy()

    /** Re-loads the content of the slide at [slideIndex]. */
    fun refreshSlideContent(slideIndex: Double)

    /** Mounts the content of [index] into [holder]. */
    fun setContent(holder: ItemHolder, index: Double, force: Boolean?)

    /** Centre point of the viewport. */
    fun getViewportCenterPoint(): Point

    /** Re-measures the viewport and every element; [force] ignores the size cache. */
    fun updateSize(force: Boolean?)

    /** Applies [opacity] to the backdrop. */
    fun applyBgOpacity(opacity: Double)

    /** Marks that a mouse is connected. */
    fun mouseDetected()

    /** Sets the gallery scroll offset to [x], [y]. */
    fun setScrollOffset(x: Double, y: Double)

    /** Returns the thumbnail bounds of the first slide, or `null`. */
    fun getThumbBounds(): Bounds?

    /** Whether looping is enabled and there is more than one slide. */
    fun canLoop(): Boolean
}
