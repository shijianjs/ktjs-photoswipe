package io.github.shijianjs.ktjs.photoswipe.core

import io.github.shijianjs.ktjs.photoswipe.slide.Content
import kotlin.js.JsAny

/**
 * The data and event layer shared by [PhotoSwipeCore] and [PhotoSwipeLightbox], upstream
 * `PhotoSwipeBase extends Eventable`.
 *
 * Both classes repeat these members rather than inheriting them: an `external` class cannot take
 * declared members from an external interface, and the compiler rejects it. This interface exists so
 * the shared shape is written down once — a function can still accept `PhotoSwipeBase` when it only
 * needs to register listeners.
 */
external interface PhotoSwipeBase {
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
}
