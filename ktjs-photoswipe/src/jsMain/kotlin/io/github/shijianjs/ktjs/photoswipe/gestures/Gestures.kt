package io.github.shijianjs.ktjs.photoswipe.gestures

import io.github.shijianjs.ktjs.photoswipe.core.PhotoSwipeCore
import io.github.shijianjs.ktjs.photoswipe.core.Point
import web.pointer.PointerEvent

/** Pointer gesture state of the core gallery, upstream `class Gestures`. */
external class Gestures {
    /** The core gallery. */
    val pswp: PhotoSwipeCore

    /** Axis of the current drag, `"x"`, `"y"` or `null`. */
    var dragAxis: String?

    /** First active pointer. */
    var p1: Point

    /** Second active pointer. */
    var p2: Point

    /** Previous position of the first pointer. */
    var prevP1: Point

    /** Previous position of the second pointer. */
    var prevP2: Point

    /** Starting position of the first pointer. */
    var startP1: Point

    /** Starting position of the second pointer. */
    var startP2: Point

    /** Current drag velocity. */
    var velocity: Point

    /** Whether touch is supported. */
    var supportsTouch: Boolean

    /** Whether two or more pointers are active. */
    var isMultitouch: Boolean

    /** Whether a drag is in progress. */
    var isDragging: Boolean

    /** Whether a pinch-zoom gesture is in progress. */
    var isZooming: Boolean

    /** Animation-frame id of the render loop, `null` when stopped. */
    var raf: Double?

    /** Drag handler. */
    var drag: DragHandler

    /** Pinch-zoom handler (named `zoomLevels` upstream). */
    var zoomLevels: ZoomHandler

    /** Tap handler. */
    var tapHandler: TapHandler

    /** Handles a pointer-down event. */
    fun onPointerDown(e: PointerEvent)

    /** Handles a pointer-move event. */
    fun onPointerMove(e: PointerEvent)

    /** Handles a pointer-up event. */
    fun onPointerUp(e: PointerEvent)
}

/** Drag handler used by [Gestures], upstream `class DragHandler`. */
external class DragHandler {
    /** The owning gestures object. */
    val gestures: Gestures

    /** The core gallery. */
    val pswp: PhotoSwipeCore

    /** Pan position at the start of the drag. */
    var startPan: Point

    /** Starts a drag. */
    fun start()

    /** Updates the drag state. */
    fun change()

    /** Finishes a drag. */
    fun end()
}

/** Pinch-zoom handler used by [Gestures], upstream `class ZoomHandler`. */
external class ZoomHandler {
    /** The owning gestures object. */
    val gestures: Gestures

    /** Starts a pinch-zoom gesture. */
    fun start()

    /** Updates the pinch-zoom gesture. */
    fun change()

    /** Ends the pinch-zoom gesture. */
    fun end()

    /** Corrects the pan offset after a zoom, or after an external zoom change. */
    fun correctZoomPan(ignoreGesture: Boolean?)
}

/** Single/double tap handler used by [Gestures], upstream `class TapHandler`. */
external class TapHandler {
    /** The owning gestures object. */
    val gestures: Gestures

    /** Handles a click. */
    fun click(point: Point, originalEvent: PointerEvent)

    /** Handles a tap. */
    fun tap(point: Point, originalEvent: PointerEvent)

    /** Handles a double tap. */
    fun doubleTap(point: Point, originalEvent: PointerEvent)
}
