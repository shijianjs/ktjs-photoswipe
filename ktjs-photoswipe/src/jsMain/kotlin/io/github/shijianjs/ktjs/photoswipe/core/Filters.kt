package io.github.shijianjs.ktjs.photoswipe.core

import io.github.shijianjs.ktjs.photoswipe.slide.Content
import io.github.shijianjs.ktjs.photoswipe.ui.UIElementData
import kotlin.js.JsAny
import kotlin.js.unsafeCast
import web.html.HTMLAnchorElement
import web.html.HTMLElement
import web.mouse.MouseEvent
import web.pointer.PointerEvent

/**
 * Typed filter layer over upstream `PhotoSwipeFiltersMap` (`core/eventable.d.ts`).
 *
 * [PhotoSwipeFilters] holds one key per upstream filter, carrying the exact Kotlin function type.
 * Registering through `addFilter(key, priority) { ... }` checks the callback's parameters and
 * return value; [PhotoSwipeFilterHandle] keeps the same callback for `removeFilter`.
 */

/** Upstream `placeholderSrc` filter result: `string | false`. */
external interface PlaceholderSrc

/** Uses an image URL as the placeholder. */
fun PlaceholderSrc(url: String): PlaceholderSrc = url.unsafeCast<PlaceholderSrc>()

/** Built-in placeholder-source values. */
object PlaceholderSrcs {
    /** Upstream `false`: no image-based placeholder. */
    val disabled: PlaceholderSrc get() = false.unsafeCast<PlaceholderSrc>()
}

/** A typed filter name carrying its upstream callback type [F]. */
class PhotoSwipeFilterKey<F : Function<*>>(val name: String)

/** Every filter upstream applies, with its exact Kotlin function type. */
object PhotoSwipeFilters {
    /** Modifies the total number of slides. */
    val numItems = PhotoSwipeFilterKey<(Double, DataSource?) -> Double>("numItems")

    /** Modifies normalised slide data for an index. */
    val itemData = PhotoSwipeFilterKey<(SlideData, Double) -> SlideData>("itemData")

    /** Modifies item data parsed from a DOM thumbnail. */
    val domItemData =
        PhotoSwipeFilterKey<(SlideData, HTMLElement, HTMLAnchorElement) -> SlideData>("domItemData")

    /** Modifies the index of the clicked thumbnail. */
    val clickedIndex = PhotoSwipeFilterKey<(Double, MouseEvent, PhotoSwipeLightbox) -> Double>("clickedIndex")

    /** Modifies or disables the image-based placeholder. */
    val placeholderSrc = PhotoSwipeFilterKey<(PlaceholderSrc, Content) -> PlaceholderSrc>("placeholderSrc")

    /** Overrides whether the content is currently loading. */
    val isContentLoading = PhotoSwipeFilterKey<(Boolean, Content) -> Boolean>("isContentLoading")

    /** Overrides whether the content can be zoomed. */
    val isContentZoomable = PhotoSwipeFilterKey<(Boolean, Content) -> Boolean>("isContentZoomable")

    /** Overrides whether the placeholder should be used. */
    val useContentPlaceholder = PhotoSwipeFilterKey<(Boolean, Content) -> Boolean>("useContentPlaceholder")

    /** Overrides whether the placeholder stays after loading. */
    val isKeepingPlaceholder = PhotoSwipeFilterKey<(Boolean, Content) -> Boolean>("isKeepingPlaceholder")

    /** Replaces the element shown when content fails to load. */
    val contentErrorElement = PhotoSwipeFilterKey<(HTMLElement, Content) -> HTMLElement>("contentErrorElement")

    /** Modifies a UI element being created. */
    val uiElement = PhotoSwipeFilterKey<(HTMLElement, UIElementData) -> HTMLElement>("uiElement")

    /** Chooses the thumbnail element the opening zoom animates from. */
    val thumbEl = PhotoSwipeFilterKey<(HTMLElement?, SlideData, Double) -> HTMLElement>("thumbEl")

    /** Modifies the thumbnail bounds the opening zoom animates from. */
    val thumbBounds = PhotoSwipeFilterKey<(Bounds?, SlideData, Double) -> Bounds?>("thumbBounds")

    /** Overrides the width used to generate `srcset` `sizes`. */
    val srcsetSizesWidth = PhotoSwipeFilterKey<(Double, Content) -> Double>("srcsetSizesWidth")

    /** Overrides whether a pointer event's default browser behaviour is prevented. */
    val preventPointerEvent =
        PhotoSwipeFilterKey<(Boolean, PointerEvent, String) -> Boolean>("preventPointerEvent")
}

/** Handle returned by typed [addFilter]; pass it to [removeFilter] to unregister. */
class PhotoSwipeFilterHandle<F : Function<*>> internal constructor(
    internal val key: PhotoSwipeFilterKey<F>,
    internal val fn: F,
)

/** Registers a typed filter on the core gallery. */
fun <F : Function<*>> PhotoSwipeCore.addFilter(
    key: PhotoSwipeFilterKey<F>,
    priority: Double? = null,
    fn: F,
): PhotoSwipeFilterHandle<F> = registerTypedFilter(
    { name, callback, p -> addFilter(name, callback, p) },
    key,
    fn,
    priority,
)

/** Registers a typed filter on the lightbox. */
fun <F : Function<*>> PhotoSwipeLightbox.addFilter(
    key: PhotoSwipeFilterKey<F>,
    priority: Double? = null,
    fn: F,
): PhotoSwipeFilterHandle<F> = registerTypedFilter(
    { name, callback, p -> addFilter(name, callback, p) },
    key,
    fn,
    priority,
)

/** Removes a typed filter from the core gallery. */
fun <F : Function<*>> PhotoSwipeCore.removeFilter(handle: PhotoSwipeFilterHandle<F>) {
    removeFilter(handle.key.name, asJsFilter(handle.fn))
}

/** Removes a typed filter from the lightbox. */
fun <F : Function<*>> PhotoSwipeLightbox.removeFilter(handle: PhotoSwipeFilterHandle<F>) {
    removeFilter(handle.key.name, asJsFilter(handle.fn))
}

/** Applies a named filter, returning the first argument after all handlers ran. */
fun PhotoSwipeCore.applyFilter(key: PhotoSwipeFilterKey<*>, vararg args: JsAny): JsAny =
    applyFilters(key.name, *args)

/** Applies a named filter, returning the first argument after all handlers ran. */
fun PhotoSwipeLightbox.applyFilter(key: PhotoSwipeFilterKey<*>, vararg args: JsAny): JsAny =
    applyFilters(key.name, *args)

private fun <F : Function<*>> registerTypedFilter(
    add: (String, (JsAny) -> JsAny, Double?) -> Unit,
    key: PhotoSwipeFilterKey<F>,
    fn: F,
    priority: Double?,
): PhotoSwipeFilterHandle<F> {
    add(key.name, asJsFilter(fn), priority)
    return PhotoSwipeFilterHandle(key, fn)
}

/** Upstream calls `filter.fn.apply(this, args)`, i.e. a JS function with the declared arity. */
private val asJsFilter: (Function<*>) -> (JsAny) -> JsAny = js("(fn) => fn")
