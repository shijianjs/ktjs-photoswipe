package io.github.shijianjs.ktjs.photoswipe.slide

import kotlin.js.unsafeCast

/** Panning axis, upstream `Axis` (`'x' | 'y'`). */
sealed external interface Axis

/** Builds an [Axis] from its upstream string. */
@Suppress("FunctionName")
fun Axis(value: String): Axis = value.unsafeCast<Axis>()

/** The two panning axes. */
object Axes {
    /** Horizontal axis. */
    val x: Axis get() = Axis("x")

    /** Vertical axis. */
    val y: Axis get() = Axis("y")
}

/** Pan bounds of one slide, upstream `class PanBounds` (`slide/pan-bounds.js`). */
external class PanBounds {
    /** The slide these bounds belong to. */
    val slide: Slide

    /** Zoom level these bounds were calculated for. */
    var currZoomLevel: Double

    /** Centre of the allowed pan area. */
    var center: PanOffset

    /** Maximum pan offset. */
    var max: PanOffset

    /** Minimum pan offset. */
    var min: PanOffset

    /** Recalculates the bounds for [currZoomLevel]. */
    fun update(currZoomLevel: Double)

    /** Recalculates the bounds for one axis. */
    fun _updateAxis(axis: Axis)

    /** Resets the bounds. */
    fun reset()

    /** Clamps [panOffset] to the allowed range on [axis]. */
    fun correctPan(axis: Axis, panOffset: Double): Double
}

/** An `{ x, y }` offset of [PanBounds], upstream `Point = Record<Axis, number>`. */
external interface PanOffset {
    /** Horizontal offset. */
    var x: Double

    /** Vertical offset. */
    var y: Double
}
