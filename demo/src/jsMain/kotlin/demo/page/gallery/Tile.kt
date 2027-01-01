package demo.page.gallery

/**
 * One official PhotoSwipe demo photo.
 *
 * The thumbnails and large images are local copies of the images from
 * `https://photoswipe.com/getting-started/` (`cdn.photoswipe.com/photoswipe-demo-images`), so the
 * demo shows real photography without depending on a CDN at runtime.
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
