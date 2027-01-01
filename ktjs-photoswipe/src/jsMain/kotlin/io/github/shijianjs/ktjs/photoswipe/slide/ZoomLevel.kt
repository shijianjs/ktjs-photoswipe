package io.github.shijianjs.ktjs.photoswipe.slide

import io.github.shijianjs.ktjs.photoswipe.core.PhotoSwipeCore
import io.github.shijianjs.ktjs.photoswipe.core.PhotoSwipeOptions
import io.github.shijianjs.ktjs.photoswipe.core.Point
import io.github.shijianjs.ktjs.photoswipe.core.SlideData

/** Calculated zoom levels of one slide, upstream `class ZoomLevel` (`slide/zoom-level.js`). */
external class ZoomLevel {
    /** The core gallery, when constructed by the core. */
    val pswp: PhotoSwipeCore?

    /** The options used for the calculation. */
    val options: PhotoSwipeOptions

    /** Normalised item data of the slide. */
    val itemData: SlideData

    /** Index of the slide. */
    val index: Double

    /** Available panning area, `null` before [update]. */
    val panAreaSize: Point?

    /** Element size, `null` before [update]. */
    val elementSize: Point?

    /** Zoom level that fits the image inside the viewport. */
    val fit: Double

    /** Zoom level that fills the viewport (both axes constrained). */
    val fill: Double

    /** Zoom level that fills the viewport vertically. */
    val vFill: Double

    /** Initial zoom level, from `initialZoomLevel`. */
    val initial: Double

    /** Secondary zoom level, from `secondaryZoomLevel`. */
    val secondary: Double

    /** Maximum zoom level, from `maxZoomLevel`. */
    val max: Double

    /** Minimum zoom level, usually [fit]. */
    val min: Double

    /** Recalculates the levels from [maxWidth], [maxHeight] and [panAreaSize]. */
    fun update(maxWidth: Double, maxHeight: Double, panAreaSize: Point)
}
