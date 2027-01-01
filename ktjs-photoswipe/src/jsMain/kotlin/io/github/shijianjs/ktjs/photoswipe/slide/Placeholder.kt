package io.github.shijianjs.ktjs.photoswipe.slide

import io.github.shijianjs.ktjs.photoswipe.core.PhotoSwipeCore
import kotlin.js.JsAny
import web.html.HTMLElement

/** Low-resolution placeholder shown while content loads, upstream `class Placeholder`. */
external class Placeholder {
    /** Upstream constructor: `(imageSrc: string | false, container: HTMLElement)`. */
    constructor(imageSrc: JsAny, container: HTMLElement)

    /** The placeholder element, `null` once removed. */
    var element: HTMLElement?

    /** Resizes the placeholder to the given displayed size. */
    fun setDisplayedSize(width: Double, height: Double)

    /** Removes the placeholder from the DOM. */
    fun destroy()
}

/** Lazy content loader of the core gallery, upstream `class ContentLoader`. */
external class ContentLoader {
    /** The core gallery. */
    val pswp: PhotoSwipeCore

    /** Maximum number of cached content objects. */
    var limit: Double

    /** Loads content within [diff] slides of the current one. */
    fun updateLazy(diff: Double?)

    /** Loads the slide at [initialIndex]. */
    fun loadSlideByIndex(initialIndex: Double)

    /** Returns the content attached to [slide]. */
    fun getContentBySlide(slide: Slide): Content

    /** Adds [content] to the cache. */
    fun addToCache(content: Content)

    /** Removes the cached content at [index]. */
    fun removeByIndex(index: Double)

    /** Returns the cached content at [index], if any. */
    fun getContentByIndex(index: Double): Content?
}
