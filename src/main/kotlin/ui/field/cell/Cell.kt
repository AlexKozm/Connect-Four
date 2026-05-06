package ui.field.cell

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import data.CellState
import data.Player
import kotlinx.coroutines.delay
import org.jetbrains.compose.web.css.AnimationDirection
import org.jetbrains.compose.web.css.borderRadius
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.dom.Div
import kotlin.time.Duration.Companion.seconds

@Composable
fun Cell(
    state: CellState,
    onClick: () -> Unit,
) {

    var isAnimating by remember { mutableStateOf(false) }


    LaunchedEffect(state) {
        if (state is CellState.Filled) {
            isAnimating = true
            delay(650) // чуть больше длительности анимации
            isAnimating = false
        } else {
            isAnimating = false
        }
    }

    // Базовый Div: всегда белый, позиционирование relative, z-index 1
    Div(attrs = {
        classes(CellStyleSheet.cell)
        onClick { onClick() }
    }) {
        // 🟡 Слой 1: Падающая фишка (пока анимация активна)
        if (isAnimating && state is CellState.Filled) {
            Div(attrs = {
                classes(CellStyleSheet.cellDropping)
                classes(if (state.player == Player.Red) CellStyleSheet.redCell else CellStyleSheet.yellowCell)
            })
        }
        // 🟠 Слой 2: Статичная фишка (после падения)
        else if (state is CellState.Filled) {
            Div(attrs = {
                classes(if (state.player == Player.Red) CellStyleSheet.redCell else CellStyleSheet.yellowCell)

                style {
                    property("position", "absolute")
                    property("inset", "0")
                    borderRadius(50.percent)
                    property("z-index", "5")
                }
            })
        }
        // ⚪ Слой 3: Белый фон (остается видимым всегда, задан в .cell)
    }
}

