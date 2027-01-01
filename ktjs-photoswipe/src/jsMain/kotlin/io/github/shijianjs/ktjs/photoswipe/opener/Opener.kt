package io.github.shijianjs.ktjs.photoswipe.opener

import io.github.shijianjs.ktjs.photoswipe.core.PhotoSwipeCore

/** Opening and closing transitions of the core gallery, upstream `class Opener`. */
external class Opener {
    /** The core gallery. */
    val pswp: PhotoSwipeCore

    /** Whether the gallery is fully closed. */
    var isClosed: Boolean

    /** Whether the gallery is fully open. */
    var isOpen: Boolean

    /** Whether a closing transition is in progress. */
    var isClosing: Boolean

    /** Whether an opening transition is in progress. */
    var isOpening: Boolean

    /** Whether the opening zoom animation is enabled. */
    var _animateZoom: Boolean?

    /** Starts the opening transition. */
    fun open()

    /** Starts the closing transition. */
    fun close()
}
