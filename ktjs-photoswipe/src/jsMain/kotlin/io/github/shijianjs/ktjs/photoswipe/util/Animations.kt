package io.github.shijianjs.ktjs.photoswipe.util

import js.objects.unsafeJso
import kotlin.js.JsAny
import web.html.HTMLElement

/** Properties shared by CSS and spring animations, upstream `SharedAnimationProps`. */
external interface SharedAnimationProps {
    /** Optional animation name, used to cancel conflicting animations. */
    var name: String?

    /** Whether the animation pans the current slide. */
    var isPan: Boolean?

    /** Whether the animation moves the main scroller. */
    var isMainScroll: Boolean?

    /** Called when the animation completes. */
    var onComplete: (() -> Unit)?

    /** Called when the animation finishes or is stopped. */
    var onFinish: (() -> Unit)?
}

/** Properties of a CSS transition, upstream `CssAnimationProps`. */
external interface CssAnimationProps : SharedAnimationProps {
    /** Target element. */
    var target: HTMLElement

    /** Transition duration in ms. */
    var duration: Double?

    /** CSS easing function. */
    var easing: String?

    /** Target CSS transform. */
    var transform: String?

    /** Target CSS opacity, as a string. */
    var opacity: String?
}

/** Builds a [CssAnimationProps]. */
fun cssAnimationProps(target: HTMLElement, build: CssAnimationProps.() -> Unit): CssAnimationProps =
    unsafeJso {
        this.target = target
        build()
    }

/** Properties of a spring animation, upstream `SpringAnimationProps`. */
external interface SpringAnimationProps : SharedAnimationProps {
    /** Initial value. */
    var start: Double

    /** Target value. */
    var end: Double

    /** Initial velocity. */
    var velocity: Double

    /** Damping ratio, `0.75` by default. */
    var dampingRatio: Double?

    /** Natural frequency in rad/s, `300` by default. */
    var naturalFrequency: Double?

    /** Called on every animation frame with the interpolated value. */
    var onUpdate: (Double) -> Unit
}

/** Builds a [SpringAnimationProps]. */
fun springAnimationProps(
    start: Double,
    end: Double,
    velocity: Double,
    onUpdate: (Double) -> Unit,
    build: (SpringAnimationProps.() -> Unit)? = null,
): SpringAnimationProps = unsafeJso {
    this.start = start
    this.end = end
    this.velocity = velocity
    this.onUpdate = onUpdate
    build?.invoke(this)
}

/** One CSS transition, upstream `class CSSAnimation`. */
external class CSSAnimation {
    /** Upstream constructor: `(props)`. */
    constructor(props: CssAnimationProps)

    /** The properties this animation was started with. */
    val props: CssAnimationProps

    /** Called when the animation finishes or is stopped. */
    var onFinish: () -> Unit

    /** Stops the animation and removes its listeners. */
    fun destroy()
}

/** One spring animation, upstream `class SpringAnimation`. */
external class SpringAnimation {
    /** Upstream constructor: `(props)`. */
    constructor(props: SpringAnimationProps)

    /** The properties this animation was started with. */
    val props: SpringAnimationProps

    /** Animation-frame id. */
    var _raf: Double

    /** Called when the animation finishes or is stopped. */
    var onFinish: () -> Unit

    /** Stops the animation and cancels its frame. */
    fun destroy()
}

/** Animation manager of the core gallery, upstream `class Animations`. */
external class Animations {
    /** Currently running animations. */
    var activeAnimations: Array<JsAny>

    /** Starts a spring animation. */
    fun startSpring(props: SpringAnimationProps)

    /** Starts a CSS transition. */
    fun startTransition(props: CssAnimationProps)

    /** Stops one animation. */
    fun stop(animation: JsAny)

    /** Stops all animations. */
    fun stopAll()

    /** Stops all pan animations. */
    fun stopAllPan()

    /** Stops the main scroller animation. */
    fun stopMainScroll()

    /** Whether any pan animation is running. */
    fun isPanRunning(): Boolean
}
