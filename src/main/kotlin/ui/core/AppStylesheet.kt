package ui.core

import org.jetbrains.compose.web.css.AlignItems
import org.jetbrains.compose.web.css.CSSRulesHolderState
import org.jetbrains.compose.web.css.Color
import org.jetbrains.compose.web.css.DisplayStyle
import org.jetbrains.compose.web.css.JustifyContent
import org.jetbrains.compose.web.css.StyleSheet
import org.jetbrains.compose.web.css.alignItems
import org.jetbrains.compose.web.css.backgroundColor
import org.jetbrains.compose.web.css.display
import org.jetbrains.compose.web.css.justifyContent
import org.jetbrains.compose.web.css.margin
import org.jetbrains.compose.web.css.minHeight
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.vh

private val AppStylesheetHolder = CSSRulesHolderState()
object AppStylesheet : AppStyleSheetEntry()
open class AppStyleSheetEntry : StyleSheet(AppStylesheetHolder) {
    init {
        "body" {
            display(DisplayStyle.Flex)
            justifyContent(JustifyContent.Center)
            alignItems(AlignItems.Center)
            minHeight(100.vh)
            margin(0.px)
            backgroundColor(Color.lightslategray)
        }
    }
}


