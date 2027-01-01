package demo.page.gallery

/**
 * One official PhotoSwipe demo photo.
 *
 * The thumbnails (400px `img-400.jpg`) and large images (1000px `img-1000.jpg`) are local copies of
 * the images from `https://photoswipe.com/getting-started/`
 * (`cdn.photoswipe.com/photoswipe-demo-images`), so the demo shows real photography without
 * depending on a CDN at runtime. The 400px variant matches the 5-column tile size at 1x–2x DPR.
 */
internal data class Tile(
    val index: Int,
    val id: Int,
    val width: Int,
    val height: Int,
    val thumbWidth: Int,
    val thumbHeight: Int,
) {
    val thumbSrc: String get() = "gallery/photo-$id-thumb.jpg"
    val largeSrc: String get() = "gallery/photo-$id-large.jpg"
}
