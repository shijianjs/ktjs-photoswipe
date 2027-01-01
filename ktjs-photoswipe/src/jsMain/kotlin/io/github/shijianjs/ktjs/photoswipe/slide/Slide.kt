package io.github.shijianjs.ktjs.photoswipe.slide

import io.github.shijianjs.ktjs.photoswipe.core.AnimationDuration
import io.github.shijianjs.ktjs.photoswipe.core.Bounds
import io.github.shijianjs.ktjs.photoswipe.core.PhotoSwipeCore
import io.github.shijianjs.ktjs.photoswipe.core.Point
import io.github.shijianjs.ktjs.photoswipe.core.SlideData
import web.html.HTMLDivElement
import web.html.HTMLElement

/**
 * One slide of the core gallery, upstream `class Slide` (`slide/slide.js`).
 *
 * Reachable through `contentInit` / `slideInit` / `loadComplete` events and `pswp.currSlide`.
 */
external class Slide {
    /** Normalised item data of this slide. */
    var data: SlideData

    /** Index of this slide in the data source. */
    var index: Double

    /** The core gallery. */
    val pswp: PhotoSwipeCore

    /** Whether this slide is the active one. */
    var isActive: Boolean

    /** Device pixel ratio used for srcset selection. */
    var currentResolution: Double

    /** Area available for panning. */
    var panAreaSize: Point

    /** Current pan offset. */
    var pan: Point

    /** Whether this is the first slide of the gallery. */
    var isFirstSlide: Boolean

    /** Zoom levels calculated for this slide. */
    var zoomLevels: ZoomLevel

    /** The content object of this slide. */
    var content: Content

    /** Container element of this slide. */
    var container: HTMLDivElement

    /** Element the content is mounted into, `null` before [append]. */
    var holderElement: HTMLElement?

    /** Current zoom level. */
    var currZoomLevel: Double

    /** Intrinsic width of the slide content. */
    var width: Double

    /** Intrinsic height of the slide content. */
    var height: Double

    /** Whether the heavy image/DOM part has been appended. */
    var heavyAppended: Boolean

    /** Pan bounds of the current zoom level. */
    val bounds: PanBounds

    /** Previously rendered width. */
    var prevDisplayedWidth: Double

    /** Previously rendered height. */
    var prevDisplayedHeight: Double

    /** Marks the slide active or inactive. */
    fun setIsActive(isActive: Boolean)

    /** Appends the slide into [holderElement]. */
    fun append(holderElement: HTMLElement)

    /** Starts loading the slide content. */
    fun load()

    /** Appends the heavy image/DOM part of the slide. */
    fun appendHeavy()

    /** Activates the slide. */
    fun activate()

    /** Deactivates the slide. */
    fun deactivate()

    /** Destroys the slide and its content. */
    fun destroy()

    /** Recalculates the slide size. */
    fun resize()

    /** Recalculates the content size. */
    fun updateContentSize(force: Boolean?)

    /** Reports whether the size changed to [width] x [height]. */
    fun sizeChanged(width: Double, height: Double): Boolean

    /** Returns the placeholder element while the content is loading. */
    fun getPlaceholderElement(): HTMLElement?

    /** Zooms to [destZoomLevel] around [centerPoint]. */
    fun zoomTo(
        destZoomLevel: Double,
        centerPoint: Point?,
        transitionDuration: AnimationDuration?,
        ignoreBounds: Boolean?,
    )

    /** Toggles between the initial and secondary zoom level. */
    fun toggleZoom(centerPoint: Point?)

    /** Sets the current zoom level without animating. */
    fun setZoomLevel(currZoomLevel: Double)

    /** Calculates the pan offset needed to zoom towards [point] on [axis]. */
    fun calculateZoomToPanOffset(axis: String, point: Point?, prevZoomLevel: Double?): Double

    /** Pans the slide to [panX], [panY]. */
    fun panTo(panX: Double, panY: Double)

    /** Whether the current zoom level allows panning. */
    fun isPannable(): Boolean

    /** Whether the slide content can be zoomed. */
    fun isZoomable(): Boolean

    /** Applies the current zoom and pan transform to the DOM. */
    fun applyCurrentZoomPan()

    /** Resets zoom and pan to the initial values. */
    fun zoomAndPanToInitial()

    /** Recalculates the intrinsic size of the slide. */
    fun calculateSize()

    /** Returns the CSS transform applied to the slide content. */
    fun getCurrentTransform(): String

    /** Returns the thumbnail bounds of the first slide, or `null`. */
    fun getThumbBounds(): Bounds?
}
