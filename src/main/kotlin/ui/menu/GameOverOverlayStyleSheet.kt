package ui.menu

import org.jetbrains.compose.web.css.*
import ui.core.AppStyleSheetEntry


object GameOverOverlayStyleSheet : AppStyleSheetEntry() {
    val overlay by style {
        position(Position.Fixed)
        property("inset", "0")
        backgroundColor(rgba(0, 0, 0, 0.6))
        display(DisplayStyle.Flex)
        justifyContent(JustifyContent.Center)
        alignItems(AlignItems.Center)
        property("z-index", "1000")
        property("pointer-events", "auto")
    }

    val overlayContent by style {
        backgroundColor(Color.white)
        padding(32.px)
        borderRadius(16.px)
        textAlign("center")
//                boxShadow(0.px, 8.px, 24.px, Color(0, 0, 0, 0.2))
    }

    val overlayAction by style {
        display(DisplayStyle.Flex)
        gap(12.px)
        justifyContent(JustifyContent.Center)
        marginTop(24.px)
    }
}