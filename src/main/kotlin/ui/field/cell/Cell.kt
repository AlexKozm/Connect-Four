package ui.field.cell

import androidx.compose.runtime.Composable
import data.CellState
import data.Player
import org.jetbrains.compose.web.css.AnimationDirection
import org.jetbrains.compose.web.dom.Div

@Composable
fun Cell(state: CellState, onClick: () -> Unit) {
    AnimationDirection.Normal
    Div(
        attrs = {
            classes(
                CellStyleSheet.cell,
                when (state) {
                    is CellState.Filled -> when(state.player) {
                        Player.Yellow -> CellStyleSheet.yellowCell
                        Player.Red -> CellStyleSheet.redCell
                    }
                    is CellState.Empty -> CellStyleSheet.emptyCell
                }
            )
            onClick { onClick() }
        }
    )
}

