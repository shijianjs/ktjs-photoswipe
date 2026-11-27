package demo

import io.github.shijianjs.ktjs.dom.attribute.Attribute
import io.github.shijianjs.ktjs.dom.attribute.dataAttribute
import io.github.shijianjs.ktjs.dom.attribute.dataIntAttribute
import web.html.HTMLElement

/**
 * The `data-*` hooks this demo writes, each declared once.
 *
 * A `dataset["name"]` call site spells the name again, where a typo compiles and silently
 * selects nothing. Here the name exists once and the call site is a typed assignment.
 */

/** The tile's full height, for photoswipe. */
val HTMLElement.dataPswpHeightAttr: Attribute<Int>
    get() = dataIntAttribute("pswpHeight")

/** The tile's full width, for photoswipe. */
val HTMLElement.dataPswpWidthAttr: Attribute<Int>
    get() = dataIntAttribute("pswpWidth")

/** The photoswipe role of the element. */
val HTMLElement.dataRoleAttr: Attribute<String>
    get() = dataAttribute("role")
