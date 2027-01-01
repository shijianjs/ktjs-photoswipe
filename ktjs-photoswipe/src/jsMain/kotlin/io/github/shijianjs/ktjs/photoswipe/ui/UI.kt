package io.github.shijianjs.ktjs.photoswipe.ui

import io.github.shijianjs.ktjs.photoswipe.core.PhotoSwipeCore
import kotlin.js.JsAny

/**
 * The UI controller of the core gallery, upstream `class UI`.
 *
 * Created by `PhotoSwipe` when it opens; `uiRegister` fires inside [init] before the registered
 * elements are instantiated.
 */
external class UI {
    /** The gallery this controller belongs to. */
    val pswp: PhotoSwipeCore

    /** Whether [init] has finished registering elements. */
    val isRegistered: Boolean

    /** Registered element descriptions, modifiable during `uiRegister`. */
    val uiElementsData: Array<UIElementData>

    /** Created [UIElement] instances and deferred [UIElementData] entries. */
    val items: Array<JsAny>

    /** Updates the loading indicator, wired up by the built-in preloader element. */
    var updatePreloaderVisibility: () -> Unit

    /** Registers the default elements, dispatches `uiRegister` and instantiates them. */
    fun init()

    /** Adds an element; during `uiRegister` this appends to [uiElementsData], afterwards to [items]. */
    fun registerElement(elementData: UIElementData)
}

/** One created UI element, upstream `class UIElement`. */
external class UIElement {
    /** Upstream constructor: `(pswp, data)`. */
    constructor(pswp: PhotoSwipeCore, data: UIElementData)
}
