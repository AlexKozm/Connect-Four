package ui.menu

import org.jetbrains.compose.web.css.AlignItems
import org.jetbrains.compose.web.css.Color
import org.jetbrains.compose.web.css.DisplayStyle
import org.jetbrains.compose.web.css.FlexDirection
import org.jetbrains.compose.web.css.JustifyContent
import org.jetbrains.compose.web.css.Position
import org.jetbrains.compose.web.css.alignItems
import org.jetbrains.compose.web.css.backgroundColor
import org.jetbrains.compose.web.css.border
import org.jetbrains.compose.web.css.borderRadius
import org.jetbrains.compose.web.css.bottom
import org.jetbrains.compose.web.css.color
import org.jetbrains.compose.web.css.cursor
import org.jetbrains.compose.web.css.display
import org.jetbrains.compose.web.css.flexDirection
import org.jetbrains.compose.web.css.fontSize
import org.jetbrains.compose.web.css.fontWeight
import org.jetbrains.compose.web.css.gap
import org.jetbrains.compose.web.css.height
import org.jetbrains.compose.web.css.justifyContent
import org.jetbrains.compose.web.css.left
import org.jetbrains.compose.web.css.margin
import org.jetbrains.compose.web.css.marginTop
import org.jetbrains.compose.web.css.maxWidth
import org.jetbrains.compose.web.css.padding
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.position
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.rgba
import org.jetbrains.compose.web.css.right
import org.jetbrains.compose.web.css.textAlign
import org.jetbrains.compose.web.css.top
import org.jetbrains.compose.web.css.width
import ui.core.AppStyleSheetEntry

object MenuStyleSheet : AppStyleSheetEntry() {
    val menu by style {
        width(100.percent)
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        alignItems(AlignItems.Center)
        gap(16.px)
        padding(24.px)
        backgroundColor(Color.white)
        borderRadius(16.px)
        maxWidth(400.px)
//        margin(CSSNumeric)
//        property("margin", "0 auto")
    }

    val startButton by style {
        padding(12.px, 24.px)
        backgroundColor(Color("#1a56db"))
        color(Color.white)
        border(0.px)
        borderRadius(8.px)
        cursor("pointer")
        fontWeight(600)
//        property("transition", "background 0.2s")
//        selector(":hover:not(:disabled)").style { backgroundColor(Color.blue) }
//        selector(":disabled").style {
//            backgroundColor(Color("#9ca3af"))
//            cursor("not-allowed")
//        }
    }

    val error by style {
        color(Color.red)
        fontSize(14.px)
        margin(0.px)
    }

    val overlay by style {
        position(Position.Absolute)
        top(0.px)
        left(0.px)
        right(0.px)
        bottom(0.px)
        backgroundColor(rgba(0, 0, 0, 0.6))
        width(100.percent)
        height(100.percent)
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.Center)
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