package io.github.shijianjs.ktjs.photoswipe.ui

import io.github.shijianjs.ktjs.photoswipe.core.PhotoSwipeCore
import io.github.shijianjs.ktjs.photoswipe.core.StringOrDouble
import js.objects.unsafeJso
import kotlin.js.unsafeCast
import web.html.HTMLElement
import web.mouse.MouseEvent

/**
 * Data describing one UI element, upstream `UIElementData`.
 *
 * PhotoSwipe emits `uiRegister` while building its UI; a listener can append a [UIElementData] to
 * `pswp.ui?.uiElementsData` or call `pswp.ui?.registerElement(data)` to add a custom button.
 */
external interface UIElementData {
    /** Unique name of the element. */
    var name: String?

    /** Extra CSS class added to the element. */
    var className: String?

    /** Inner markup or custom-SVG definition. */
    var html: UIElementMarkup?

    /** Whether the element is a `<button>`. */
    var isButton: Boolean?

    /** Tag name of the element, upstream `keyof HTMLElementTagNameMap`. */
    var tagName: String?

    /** Native `title` attribute. */
    var title: String?

    /** Accessible label. */
    var ariaLabel: String?

    /** Called once after the element is created. */
    var onInit: ((HTMLElement, PhotoSwipeCore) -> Unit)?

    /** Either a `PhotoSwipe` method name or a click handler. */
    var onClick: UIElementClickAction?

    /** Container the element is appended to. */
    var appendTo: UIElementAppendTo?

    /** Sort order; defaults to `0`. */
    var order: Double?
}

/** Builds a [UIElementData] object. */
fun uiElementData(build: UIElementData.() -> Unit): UIElementData = unsafeJso(build)

/** Upstream `UIElementMarkup`: raw HTML string or an [UIElementMarkupProps]. */
external interface UIElementMarkup

/** Uses raw HTML as the element markup. */
fun UIElementMarkup(html: String): UIElementMarkup = html.unsafeCast<UIElementMarkup>()

/** Uses structured SVG markup. */
fun UIElementMarkup(props: UIElementMarkupProps): UIElementMarkup = props.unsafeCast<UIElementMarkup>()

/** Structured markup of an icon, upstream `UIElementMarkupProps`. */
external interface UIElementMarkupProps {
    /** Whether [inner] is SVG path content rather than raw markup. */
    var isCustomSVG: Boolean?

    /** Inner SVG or HTML string. */
    var inner: String

    /** Outline path id used by PhotoSwipe's generated icon wrapper. */
    var outlineID: String?

    /** ViewBox size of the generated SVG. */
    var size: StringOrDouble?
}

/** Builds an [UIElementMarkupProps]. */
fun uiElementMarkupProps(build: UIElementMarkupProps.() -> Unit): UIElementMarkupProps = unsafeJso(build)

/** Upstream `onClick` of `UIElementData`: a `PhotoSwipe` method name or a custom handler. */
external interface UIElementClickAction

/** Uses a `PhotoSwipe` method name such as `"prev"` or `"close"`. */
fun UIElementClickAction(method: String): UIElementClickAction = method.unsafeCast<UIElementClickAction>()

/** Uses a custom click handler receiving the event, the element and the core gallery. */
fun UIElementClickAction(handler: (MouseEvent, HTMLElement, PhotoSwipeCore) -> Unit): UIElementClickAction =
    handler.unsafeCast<UIElementClickAction>()

/** Built-in `PhotoSwipe` methods accepted by `UIElementData.onClick`. */
object UIElementClickMethods {
    /** Go to the previous slide. */
    val prev: UIElementClickAction get() = UIElementClickAction("prev")

    /** Go to the next slide. */
    val next: UIElementClickAction get() = UIElementClickAction("next")

    /** Close the gallery. */
    val close: UIElementClickAction get() = UIElementClickAction("close")

    /** Toggle zoom on the current slide. */
    val toggleZoom: UIElementClickAction get() = UIElementClickAction("toggleZoom")
}

/** Upstream `appendTo` of `UIElementData`: `"bar" | "wrapper" | "root"`. */
sealed external interface UIElementAppendTo

/** Builds an [UIElementAppendTo] from its upstream string. */
@Suppress("FunctionName")
fun UIElementAppendTo(value: String): UIElementAppendTo = value.unsafeCast<UIElementAppendTo>()

/** Containers a UI element can be appended to. */
object UIElementAppendTos {
    /** The top bar. */
    val bar: UIElementAppendTo get() = UIElementAppendTo("bar")

    /** The slide wrapper. */
    val wrapper: UIElementAppendTo get() = UIElementAppendTo("wrapper")

    /** The gallery root. */
    val root: UIElementAppendTo get() = UIElementAppendTo("root")
}

/** Names of the six UI elements PhotoSwipe registers by default, upstream `DefaultUIElements`. */
object DefaultUIElements {
    /** Previous-arrow button. */
    const val ARROW_PREV: String = "arrowPrev"

    /** Next-arrow button. */
    const val ARROW_NEXT: String = "arrowNext"

    /** Close button. */
    const val CLOSE: String = "close"

    /** Zoom button. */
    const val ZOOM: String = "zoom"

    /** Slide counter. */
    const val COUNTER: String = "counter"

    /** Loading indicator. */
    const val PRELOADER: String = "preloader"
}
