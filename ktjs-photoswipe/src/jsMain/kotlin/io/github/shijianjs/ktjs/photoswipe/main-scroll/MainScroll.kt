package io.github.shijianjs.ktjs.photoswipe.mainScroll

import io.github.shijianjs.ktjs.photoswipe.core.PhotoSwipeCore
import io.github.shijianjs.ktjs.photoswipe.slide.Slide
import js.objects.unsafeJso
import web.html.HTMLDivElement

/** One slide slot in the horizontal scroller, upstream `ItemHolder`. */
external interface ItemHolder {
    /** The holder element passed to `pswp.setContent(holder, index)`. */
    var el: HTMLDivElement

    /** The slide currently mounted in this holder. */
    var slide: Slide?
}

/** Builds an [ItemHolder]. */
fun itemHolder(el: HTMLDivElement, slide: Slide? = null): ItemHolder = unsafeJso {
    this.el = el
    this.slide = slide
}

/** Horizontal slide scroller of the core gallery, upstream `class MainScroll`. */
external class MainScroll {
    /** The core gallery. */
    val pswp: PhotoSwipeCore

    /** Current horizontal scroll offset. */
    var x: Double

    /** Width of one slide slot. */
    var slideWidth: Double

    /** The holders currently in the DOM. */
    var itemHolders: Array<ItemHolder>

    /** Recalculates the positions and optionally resizes every slide. */
    fun resize(resizeSlides: Boolean?)

    /** Resets the scroll position to the current slide. */
    fun resetPosition()

    /** Appends all [itemHolders] to the DOM. */
    fun appendHolders()

    /** Whether the gallery has more than one slide and can be swiped horizontally. */
    fun canBeSwiped(): Boolean

    /** Moves the index by [diff], optionally animating with [velocityX]. */
    fun moveIndexBy(diff: Double, animate: Boolean?, velocityX: Double?): Boolean

    /** Returns the horizontal offset of the current slide. */
    fun getCurrSlideX(): Double

    /** Whether the scroller is shifted away from a slide boundary. */
    fun isShifted(): Boolean

    /** Updates the current slide index from the scroll offset. */
    fun updateCurrItem()

    /** Moves the scroller to [x]. */
    fun moveTo(x: Double, dragging: Boolean?)
}
