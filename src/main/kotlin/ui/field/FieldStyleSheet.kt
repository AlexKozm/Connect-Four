package ui.field

import org.jetbrains.compose.web.attributes.AttrsScope
import org.jetbrains.compose.web.css.*
import org.w3c.dom.HTMLDivElement
import ui.core.AppStyleSheetEntry

object FieldStyleSheet : AppStyleSheetEntry() {
    val field by style {
        display(DisplayStyle.Grid)
        gap(8.px)
        property("width", "clamp(280px, 80vw, 600px)")
        backgroundColor(Color.blue)
        padding(12.px)
        borderRadius(12.px)
        property("z-index", "10")
    }

    fun AttrsScope<HTMLDivElement>.applySizesStyles(length: Int, height: Int) = this.style {
        gridTemplateColumns("repeat($length, 1fr)")
        gridTemplateRows("repeat($height, 1fr)")
        property("aspect-ratio", "$length / $height")
    }
}

