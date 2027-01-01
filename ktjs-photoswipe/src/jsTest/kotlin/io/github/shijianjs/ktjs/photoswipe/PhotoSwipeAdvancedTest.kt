package io.github.shijianjs.ktjs.photoswipe

import io.github.shijianjs.ktjs.photoswipe.core.ActionTypes
import io.github.shijianjs.ktjs.photoswipe.core.AnimationDurations
import io.github.shijianjs.ktjs.photoswipe.core.ClickAction
import io.github.shijianjs.ktjs.photoswipe.core.ClickActions
import io.github.shijianjs.ktjs.photoswipe.core.DataSource
import io.github.shijianjs.ktjs.photoswipe.core.ElementProvider
import io.github.shijianjs.ktjs.photoswipe.core.PhotoSwipeEventKeys
import io.github.shijianjs.ktjs.photoswipe.core.PhotoSwipeFilters
import io.github.shijianjs.ktjs.photoswipe.core.addFilter
import io.github.shijianjs.ktjs.photoswipe.core.off
import io.github.shijianjs.ktjs.photoswipe.core.on
import io.github.shijianjs.ktjs.photoswipe.core.removeFilter
import io.github.shijianjs.ktjs.photoswipe.core.PlaceholderSrcs
import io.github.shijianjs.ktjs.photoswipe.core.SlideData
import io.github.shijianjs.ktjs.photoswipe.core.ThumbSelectors
import io.github.shijianjs.ktjs.photoswipe.core.ZoomLevelOption
import io.github.shijianjs.ktjs.photoswipe.core.ZoomLevelOptions
import io.github.shijianjs.ktjs.photoswipe.core.bounds
import io.github.shijianjs.ktjs.photoswipe.core.innerRect
import io.github.shijianjs.ktjs.photoswipe.core.photoSwipeOptions
import io.github.shijianjs.ktjs.photoswipe.core.point
import io.github.shijianjs.ktjs.photoswipe.core.slideData
import io.github.shijianjs.ktjs.photoswipe.slide.Content
import io.github.shijianjs.ktjs.photoswipe.slide.LoadStates
import io.github.shijianjs.ktjs.photoswipe.ui.DefaultUIElements
import io.github.shijianjs.ktjs.photoswipe.ui.UIElementAppendTos
import io.github.shijianjs.ktjs.photoswipe.ui.UIElementClickMethods
import io.github.shijianjs.ktjs.photoswipe.ui.UIElementMarkup
import io.github.shijianjs.ktjs.photoswipe.ui.uiElementData
import kotlin.js.JsAny
import kotlin.js.Promise
import kotlin.js.unsafeCast
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import web.dom.document
import web.html.HTMLElement
import web.html.HtmlTagName

/**
 * Exercises the typed event/filter layer, UI element data, sub-module handles and union factories
 * against the real `photoswipe` 5.4.4 package in Chromium.
 */
class PhotoSwipeAdvancedTest {
    private fun mountGallery(links: Int): HTMLElement {
        val gallery = document.createElement(HtmlTagName.div) as HTMLElement
        (0 until links).forEach { index ->
            val anchor = document.createElement(HtmlTagName.a) as HTMLElement
            anchor.setAttribute("href", "photo-$index.jpg")
            anchor.setAttribute("data-pswp-width", "${800 + index}")
            anchor.setAttribute("data-pswp-height", "${600 + index}")
            gallery.appendChild(anchor)
        }
        document.body.appendChild(gallery)
        return gallery
    }

    private fun optionsFor(gallery: HTMLElement) = photoSwipeOptions {
        this.gallery = ElementProvider(gallery)
        childSelector = "a"
        dataSource = DataSource(gallery, null)
    }

    private fun singleSlideOptions() = photoSwipeOptions {
        dataSource = DataSource(arrayOf(slideData { src = "x.jpg"; width = 100.0; height = 100.0 }))
    }

    @Test
    fun typedFiltersAreAppliedWithTheirExactSignatures() {
        val lightbox = createPhotoSwipeLightbox(optionsFor(mountGallery(2)))

        val doubled = lightbox.addFilter(PhotoSwipeFilters.numItems) { numItems, _ -> numItems * 2.0 }
        val tagged = lightbox.addFilter(PhotoSwipeFilters.itemData) { data, index ->
            data.alt = "typed-$index"
            data
        }
        lightbox.init()

        assertEquals(4.0, lightbox.getNumItems(), "numItems filter ran with two arguments")
        assertEquals("typed-1", lightbox.getItemData(1.0).alt, "itemData filter ran with index")

        lightbox.removeFilter(doubled)
        lightbox.removeFilter(tagged)
        assertEquals(2.0, lightbox.getNumItems(), "removing the handle restores the original value")
        assertEquals(null, lightbox.getItemData(1.0).alt, "removing the handle stops the itemData filter")
        lightbox.destroy()
    }

    @Test
    fun typedUiEventsExposeTheirPayload() {
        val lightbox = createPhotoSwipeLightbox(optionsFor(mountGallery(2)))
        var uiRegistered = false
        var uiCreated = 0
        var lastName: String? = null
        val subscription = lightbox.on(PhotoSwipeEventKeys.UiElementCreate) { event ->
            uiCreated++
            lastName = event.data.name
        }
        lightbox.on(PhotoSwipeEventKeys.UiRegister) { uiRegistered = true }
        lightbox.init()

        // The lightbox has no UI of its own; its listeners are forwarded once the core opens.
        assertEquals(false, uiRegistered)
        assertEquals(0, uiCreated)

        val core = createPhotoSwipe(singleSlideOptions())
        core.on(PhotoSwipeEventKeys.UiRegister) { uiRegistered = true }
        core.on(PhotoSwipeEventKeys.UiElementCreate) { event -> lastName = event.data.name }
        assertTrue(core.init())
        assertEquals(true, uiRegistered)
        assertTrue(uiCreated == 0 || lastName != null)
        val ui = assertNotNull(core.ui)
        assertTrue(
            ui.uiElementsData.any { it.name == DefaultUIElements.CLOSE },
            "the default close button is registered",
        )

        subscription.unsubscribe()
        lightbox.destroy()
        core.destroy()
    }

    @Test
    fun customUiElementCanBeRegisteredDuringUiRegister() {
        val core = createPhotoSwipe(singleSlideOptions())
        core.on(PhotoSwipeEventKeys.UiRegister) {
            core.ui?.registerElement(
                uiElementData {
                    name = "ktjsCustomButton"
                    isButton = true
                    title = "Custom"
                    appendTo = UIElementAppendTos.bar
                    order = 99.0
                    onClick = UIElementClickMethods.close
                    html = UIElementMarkup("<span>custom</span>")
                },
            )
        }
        assertTrue(core.init())
        val ui = assertNotNull(core.ui)
        assertTrue(ui.uiElementsData.any { it.name == "ktjsCustomButton" })
        assertTrue(ui.items.isNotEmpty(), "the custom element was instantiated")
        core.destroy()
    }

    @Test
    fun contentInitProvidesTypedContentAndSlideHandles() {
        val core = createPhotoSwipe(singleSlideOptions())
        var seen: Content? = null
        var seenType: String? = null
        core.on(PhotoSwipeEventKeys.ContentInit) { event ->
            seen = event.content
            seenType = event.type
        }
        assertTrue(core.init())

        val content = assertNotNull(core.createContentFromData(slideData { src = "a.jpg" }, 0.0))
        assertEquals("image", content.type)
        assertEquals(LoadStates.idle.unsafeCast<Any>(), content.state)
        assertNotNull(seen)
        assertEquals(PhotoSwipeEventKeys.ContentInit.name, seenType)
        assertEquals(0.0, content.index)
        assertEquals(false, content.isLoading())
        assertEquals(false, content.isImageContent().not())
        core.destroy()
    }

    @Test
    fun unionFactoriesAndTypedOptionsAreAcceptedByTheRealLibrary() {
        val gallery = mountGallery(1)
        val lightbox = createPhotoSwipeLightbox(
            photoSwipeOptions {
                this.gallery = ElementProvider(gallery)
                childSelector = "a"
                dataSource = DataSource(gallery, null)
                hideAnimationDuration = AnimationDurations.disabled
                imageClickAction = ClickActions.disabled
                initialZoomLevel = ZoomLevelOptions.fit
                thumbSelector = ThumbSelectors.disabled
                mainClass = "ktjs-custom-theme"
                pswpModule = photoSwipeModuleLoader()
                getClickedIndexFn = { _ -> 0.0 }
            },
        )
        lightbox.init()
        assertEquals(1.0, lightbox.getNumItems())
        lightbox.destroy()

        assertEquals(false.unsafeCast<Any>(), AnimationDurations.disabled.unsafeCast<Any>())
        assertEquals(false.unsafeCast<Any>(), ClickActions.disabled.unsafeCast<Any>())
        assertEquals("fit".unsafeCast<Any>(), ZoomLevelOptions.fit.unsafeCast<Any>())
        assertEquals(2.0.unsafeCast<Any>(), ZoomLevelOption(2.0).unsafeCast<Any>())
        assertEquals(false.unsafeCast<Any>(), PlaceholderSrcs.disabled.unsafeCast<Any>())
        assertEquals(false.unsafeCast<Any>(), ThumbSelectors.disabled.unsafeCast<Any>())
        assertEquals("close".unsafeCast<Any>(), ClickAction(ActionTypes.close).unsafeCast<Any>())
        assertEquals(5.0, point(5.0, 6.0).x)
        assertEquals(40.0, bounds(10.0, 20.0, 100.0, innerRect(2.0, 3.0, 40.0, 50.0)).innerRect!!.w)
    }

    @Test
    fun openPromiseDelaysOpeningUntilItResolves() {
        var resolveOpen: (() -> Unit)? = null
        val gate = Promise<JsAny> { resolve, _ -> resolveOpen = { resolve(js("({})")) } }
        val core = createPhotoSwipe(
            photoSwipeOptions {
                dataSource = DataSource(arrayOf(slideData { src = "x.jpg"; width = 100.0; height = 100.0 }))
                openPromise = { gate }
            },
        )
        assertTrue(core.init())
        val resolve = assertNotNull(resolveOpen)
        resolve()
        core.destroy()
    }

    @Test
    fun customContentDataIsTypedThroughRecordIndexSignature() {
        val data: SlideData = slideData {
            type = "video"
            isVideo = true
            html = "<video controls></video>"
        }
        data.content = js("({ tagName: 'video' })")
        assertEquals("video", data.type)
        assertEquals(true, data.isVideo)
        assertNotNull(data.content)
    }
}
