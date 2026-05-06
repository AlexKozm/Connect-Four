package ui.field.cell

import org.jetbrains.compose.web.css.Color
import org.jetbrains.compose.web.css.backgroundColor
import org.jetbrains.compose.web.css.borderRadius
import org.jetbrains.compose.web.css.cursor
import org.jetbrains.compose.web.css.percent
import ui.core.AppStyleSheetEntry


object CellStyleSheet : AppStyleSheetEntry() {
    val cell by style {
        borderRadius(50.percent)
        cursor("pointer")
    }
    val emptyCell by style {
        backgroundColor(Color.white)
    }
    val redCell by style {
        backgroundColor(Color.red)
    }
    val yellowCell by style {
        backgroundColor(Color.yellow)
    }
}