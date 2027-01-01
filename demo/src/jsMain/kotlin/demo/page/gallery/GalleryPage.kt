package demo.page.gallery

import demo.dataPswpHeightAttr
import demo.dataPswpWidthAttr
import demo.dataRoleAttr
import io.github.shijianjs.ktjs.demo.marker.dataActionAttr
import io.github.shijianjs.ktjs.demo.marker.dataStatusAttr
import io.github.shijianjs.ktjs.demo.page.DemoPage
import io.github.shijianjs.ktjs.demo.page.Grid
import io.github.shijianjs.ktjs.demo.page.Row
import io.github.shijianjs.ktjs.demo.page.SectionBlock
import io.github.shijianjs.ktjs.demo.style.Palette
import io.github.shijianjs.ktjs.dom.element.inlineStyle
import io.github.shijianjs.ktjs.dom.element.invoke
import io.github.shijianjs.ktjs.dom.i18n.Langs
import io.github.shijianjs.ktjs.dom.i18n.Translations
import io.github.shijianjs.ktjs.dom.i18n.invoke
import io.github.shijianjs.ktjs.photoswipe.core.DataSource
import io.github.shijianjs.ktjs.photoswipe.core.ElementProvider
import io.github.shijianjs.ktjs.photoswipe.core.PhotoSwipeEventKeys
import io.github.shijianjs.ktjs.photoswipe.core.PhotoSwipeLightbox
import io.github.shijianjs.ktjs.photoswipe.core.on
import io.github.shijianjs.ktjs.photoswipe.core.padding
import io.github.shijianjs.ktjs.photoswipe.core.photoSwipeOptions
import io.github.shijianjs.ktjs.photoswipe.createPhotoSwipeLightbox
import io.github.shijianjs.ktjs.photoswipe.photoSwipeModuleLoader
import io.github.shijianjs.ktjs.vaadin.VaadinTagName
import io.github.shijianjs.ktjs.vaadin.button.ButtonElement
import web.animations.requestAnimationFrame
import web.cssom.AlignItems
import web.cssom.Display
import web.cssom.FlexDirection
import web.cssom.ObjectFit
import web.cssom.block
import web.cssom.column
import web.cssom.constants.none
import web.cssom.cover
import web.cssom.flex
import web.cssom.pct
import web.cssom.px
import web.cssom.stretch
import web.dom.clickEvent
import web.events.addHandler
import web.html.HTMLElement
import web.html.HtmlTagName

/**
 * The gallery page: five official PhotoSwipe demo photos, a status line, and the lightbox that reads
 * both.
 *
 * The lightbox is created once — its options object is the thing being demonstrated, and rebuilding
 * it on every language switch would drop the open slide.
 */
internal class GalleryPage : DemoPage() {

    /** Each tile's label node, kept so a switch can rewrite it without touching the structure. */
    private val tileLabels: List<HTMLElement> = tiles.map { tile ->
        HtmlTagName.span { textContent = galleryTexts.current.tileLabels.getOrElse(tile.index) { "" } }
    }

    private val tileLinks: List<HTMLElement> = tiles.mapIndexed { index, tile ->
        HtmlTagName.a {
            href = tile.largeSrc
            dataPswpWidthAttr.value = tile.width
            dataPswpHeightAttr.value = tile.height
            dataRoleAttr.value = "tile"
            inlineStyle.apply {
                display = Display.block
                color = Palette.text
                // A tile is a link only because PhotoSwipe reads its children's `href`s.
                textDecoration = none
            }
        }.also { anchor ->
            anchor.append(
                HtmlTagName.div {
                    dataRoleAttr.value = "tile-body"
                    inlineStyle.apply {
                        display = Display.flex
                        flexDirection = FlexDirection.column
                        alignItems = AlignItems.stretch
                        gap = 8.px
                    }
                }.also { body ->
                    body.append(
                        HtmlTagName.img {
                            src = tile.thumbSrc
                            srcset = "${tile.thumbSrc} 1x, ${tile.largeSrc} 2x"
                            alt = galleryTexts.current.tileLabels.getOrElse(tile.index) { "" }
                            width = tile.thumbWidth
                            height = tile.thumbHeight
                            inlineStyle.apply {
                                width = 100.pct
                                height = 200.px
                                objectFit = ObjectFit.cover
                                borderRadius = 8.px
                                display = Display.block
                            }
                        },
                        tileLabels[index],
                    )
                },
            )
        }
    }

    /**
     * The gallery the lightbox reads its items from.
     *
     * Named `galleryElement`, not `gallery`: the options receiver declares `gallery` as an
     * `ElementProvider?`, and an inner receiver wins over this page's own field inside that lambda.
     */
    private val galleryElement: HTMLElement = Grid.NAME { show(260) }

    /** The status line, marked for the end-to-end suite: it mirrors the open slide index. */
    private val status: HTMLElement = HtmlTagName.p {
        dataStatusAttr.value = true
    }

    private var lightbox: PhotoSwipeLightbox? = null

    private var started = false

    private val openButton: ButtonElement = VaadinTagName.button {
        dataActionAttr.value = "open"
        clickEvent.addHandler { lightbox?.loadAndOpen(0.0, null, null) }
    }

    init {
        galleryTexts.bind(openButton) { textContent = it.open }

        val section = SectionBlock.NAME { show() }
        galleryTexts.bind(section.heading) { textContent = it.sectionHeading }
        galleryTexts.bind(section.hint) { textContent = it.sectionHint }
        section.body.append(Row.NAME { add(openButton) }, status, galleryElement)

        body.append(section.root)
        galleryElement.append(*tileLinks.toTypedArray())

        startOnceMounted()
        galleryTexts {
            val copy = it
            setTitle(copy.title)
            setSummary(copy.summary)
            tiles.forEachIndexed { index, tile ->
                val label = copy.tileLabels.getOrElse(tile.index) { "" }
                tileLabels[index].textContent = label
                (tileLinks[index].querySelector("img") as? web.html.HTMLImageElement)?.alt = label
            }
            lightbox?.options?.let { options ->
                options.closeTitle = copy.close
                options.zoomTitle = copy.zoom
                options.arrowPrevTitle = copy.prev
                options.arrowNextTitle = copy.next
            }
            renderStatus()
        }
    }

    /**
     * Builds the lightbox once the gallery is in the document.
     *
     * `init()` binds a click handler over the gallery's children, and it appends the lightbox's own
     * root to the page — both want a mounted tree, while a page's initialiser runs before the router
     * attaches the node.
     */
    private fun startOnceMounted() {
        if (started) return
        if (!galleryElement.isConnected) {
            requestAnimationFrame { _ -> startOnceMounted() }
            return
        }
        started = true

        val lightbox = createPhotoSwipeLightbox(
            photoSwipeOptions {
                this.gallery = ElementProvider(galleryElement)
                childSelector = "a"
                dataSource = DataSource(galleryElement, null)
                bgOpacity = 0.9
                showHideAnimationType = "fade"
                loop = true
                padding = padding(0.0)
                // The lightbox module ships without the core gallery; upstream needs the loader.
                pswpModule = photoSwipeModuleLoader()
                closeTitle = galleryTexts.current.close
                zoomTitle = galleryTexts.current.zoom
                arrowPrevTitle = galleryTexts.current.prev
                arrowNextTitle = galleryTexts.current.next
            },
        )
        lightbox.on(PhotoSwipeEventKeys.Change) { renderStatus() }
        lightbox.on(PhotoSwipeEventKeys.Close) { status.textContent = "" }
        lightbox.init()
        this.lightbox = lightbox
    }

    /**
     * Reads the open slide off the lightbox core.
     *
     * The core only exists after the first open, and `isOpen` is false between close and the next
     * open, so both are checked before touching the index.
     */
    private fun renderStatus() {
        val core = lightbox?.pswp ?: return
        if (!core.isOpen) return
        status.textContent = "${galleryTexts.current.status}: ${core.currIndex + 1} / ${core.getNumItems()}"
    }

    companion object : GalleryPageDefaultReference() {

        private val galleryEnglish: GalleryTexts = GalleryTexts(
            i18nLang = Langs.EN,
            title = "Gallery",
            summary = "Five real photographs from the official PhotoSwipe demo, shown in a real " +
                "lightbox with the same options object a consumer hands over.",
            sectionHeading = "Lightbox over a gallery",
            sectionHint = "Click any photo to open it; the lightbox is created lazily, so the first " +
                "click also pays for the module load.",
            open = "Open first slide",
            status = "Current slide",
            close = "Close",
            zoom = "Zoom",
            prev = "Previous",
            next = "Next",
            tileLabels = listOf("Mountain peak", "Marina Bay", "Alpine road", "Red cliffs", "Golden valley"),
        )
        private val galleryChinese: GalleryTexts = GalleryTexts(
            i18nLang = Langs.ZH_HANS,
            title = "画廊",
            summary = "五张来自 PhotoSwipe 官方示例的真实照片，装在一个真实灯箱里：用的就是使用者" +
                "交出去的那份选项对象。",
            sectionHeading = "画廊上的灯箱",
            sectionHint = "点任意照片打开；灯箱是懒建的，所以第一次点击还要付模块加载的代价。",
            open = "从第一张打开",
            status = "当前幻灯片",
            close = "关闭",
            zoom = "缩放",
            prev = "上一张",
            next = "下一张",
            tileLabels = listOf("雪山峰顶", "滨海湾", "高山公路", "赤色山崖", "金色山谷"),
        )
        private val galleryTexts: Translations<GalleryTexts> = Translations(galleryEnglish, galleryChinese)

        /** Photos 2, 7, 3, 5, 6 of `https://photoswipe.com/getting-started/`, at their 1000px variant. */
        private val tiles = listOf(
            Tile(0, 2, 668, 1000, 267, 400),
            Tile(1, 7, 750, 1000, 300, 400),
            Tile(2, 3, 1000, 667, 400, 267),
            Tile(3, 5, 1000, 667, 400, 267),
            Tile(4, 6, 1000, 667, 400, 267),
        )
    }
}
