package io.github.shijianjs.ktjs.photoswipe.slide

import io.github.shijianjs.ktjs.photoswipe.core.PhotoSwipeBase
import io.github.shijianjs.ktjs.photoswipe.core.SlideData
import js.reflect.Reflect
import kotlin.js.JsAny
import web.html.HTMLElement

/** Load state of a [Content], upstream `LoadState` (`"idle" | "loading" | "loaded" | "error"`). */
sealed external interface LoadState

/** Builds a [LoadState] from its upstream string. */
@Suppress("FunctionName")
fun LoadState(value: String): LoadState = value.unsafeCast<LoadState>()

/** The four load states upstream defines. */
object LoadStates {
    /** Not loaded yet. */
    val idle: LoadState get() = LoadState("idle")

    /** Loading in progress. */
    val loading: LoadState get() = LoadState("loading")

    /** Loaded successfully. */
    val loaded: LoadState get() = LoadState("loaded")

    /** Failed to load. */
    val error: LoadState get() = LoadState("error")
}

/**
 * The content of one slide, upstream `Content` (`ContentDefault & Record<string, any>`).
 *
 * Delivered by `contentInit`, `contentLoad`, `loadComplete` and the other content events, and the
 * extension point for custom media such as video slides.
 */
external class Content {
    /** The instance (core or lightbox) that created this content. */
    val instance: PhotoSwipeBase

    /** Normalised item data. */
    var data: SlideData

    /** Index of the slide. */
    val index: Double

    /** The image or content div once loaded. */
    var element: HTMLElement?

    /** Placeholder shown before the full content loads. */
    var placeholder: Placeholder?

    /** The slide this content is attached to. */
    var slide: Slide?

    /** Width of the displayed image. */
    var displayedImageWidth: Double

    /** Height of the displayed image. */
    var displayedImageHeight: Double

    /** Intrinsic width of the content. */
    var width: Double

    /** Intrinsic height of the content. */
    var height: Double

    /** Whether [element] is currently in the DOM. */
    var isAttached: Boolean

    /** Whether a slide has been assigned. */
    var hasSlide: Boolean

    /** Whether the image is being decoded. */
    var isDecoding: Boolean

    /** Current load state. */
    var state: LoadState

    /** Content type, upstream `"image"` / `"html"` / custom `data.type`. */
    var type: String

    /** Removes the placeholder once the content is loaded. */
    fun removePlaceholder()

    /** Starts loading the content. */
    fun load(isLazy: Boolean, reload: Boolean?)

    /** Starts loading the image element. */
    fun loadImage(isLazy: Boolean)

    /** Attaches this content to [slide]. */
    fun setSlide(slide: Slide)

    /** Called when the image finishes loading. */
    fun onLoaded()

    /** Called when the image fails to load. */
    fun onError()

    /** Whether the content is currently loading. */
    fun isLoading(): Boolean

    /** Whether the content is in the error state. */
    fun isError(): Boolean

    /** Whether this content is an image. */
    fun isImageContent(): Boolean

    /** Updates the displayed size. */
    fun setDisplayedSize(width: Double, height: Double)

    /** Whether this content can be zoomed. */
    fun isZoomable(): Boolean

    /** Updates the `sizes` attribute of the image's `srcset`. */
    fun updateSrcsetSizes()

    /** Whether a placeholder should be used. */
    fun usePlaceholder(): Boolean

    /** Starts loading the placeholder image. */
    fun lazyLoad()

    /** Whether the placeholder should be kept after loading. */
    fun keepPlaceholder(): Boolean

    /** Destroys the content and frees its element. */
    fun destroy()

    /** Displays the error element. */
    fun displayError()

    /** Appends [element] to the DOM. */
    fun append()

    /** Activates the content. */
    fun activate()

    /** Deactivates the content. */
    fun deactivate()

    /** Removes [element] from the DOM. */
    fun remove()

    /** Appends the image element to the slide. */
    fun appendImage()
}

/**
 * Sets an extra key on upstream `Content & Record<string, any>` (for example a custom video player
 * instance stored on the content by a `contentInit` handler).
 */
fun Content.extra(name: String, value: JsAny) {
    Reflect.set(this, name, value)
}
