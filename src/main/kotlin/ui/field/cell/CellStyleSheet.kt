package ui.field.cell

import org.jetbrains.compose.web.css.AnimationFillMode
import org.jetbrains.compose.web.css.AnimationTimingFunction
import org.jetbrains.compose.web.css.Color
import org.jetbrains.compose.web.css.Position
import org.jetbrains.compose.web.css.animation
import org.jetbrains.compose.web.css.backgroundColor
import org.jetbrains.compose.web.css.borderRadius
import org.jetbrains.compose.web.css.cursor
import org.jetbrains.compose.web.css.duration
import org.jetbrains.compose.web.css.fillMode
import org.jetbrains.compose.web.css.opacity
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.position
import org.jetbrains.compose.web.css.s
import org.jetbrains.compose.web.css.timingFunction
import ui.core.AppStyleSheetEntry


object CellStyleSheet : AppStyleSheetEntry() {
    val cell by style {
        borderRadius(50.percent)
        cursor("pointer")
        property("position", "relative")
        backgroundColor(Color.white)
        property("z-index", "0")
        property("overflow", "visible")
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

    private val dropAnimation by keyframes {
        from {
            property("transform", "translateY(-100vh)")
//            opacity(0)
        }
        to {
            property("transform", "translateY(0)")
//            opacity(1)
        }
    }

    val cellDropping by style {
        property("position", "absolute")
        property("inset", "0") // растягиваем ровно на ячейку
        borderRadius(50.percent)
        property("z-index", "5") // поверх статичных элементов
        animation(dropAnimation) {
            duration(0.6.s)
            timingFunction(AnimationTimingFunction.EaseIn)
            fillMode(AnimationFillMode.Forwards)
        }
    }
}