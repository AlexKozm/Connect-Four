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

    var isAnimated by remember { mutableStateOf(false) }


    LaunchedEffect(state) {
        if (state is CellState.Filled) {
            delay(650)
            isAnimated = true
        }
    }

    Div(attrs = {
        classes(CellStyleSheet.cell)
        onClick { onClick() }
    }) {
        if (!isAnimated && state is CellState.Filled) {
            Div(attrs = {
                classes(CellStyleSheet.cellDropping)
                classes(if (state.player == Player.Red) CellStyleSheet.redCell else CellStyleSheet.yellowCell)
            })
        }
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
    }
}

