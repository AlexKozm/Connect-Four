package ui.field

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import data.FieldImpl
import data.GameFlow
import data.GameImpl
import data.Player
import kotlinx.coroutines.launch
import org.jetbrains.compose.web.css.Color
import org.jetbrains.compose.web.css.DisplayStyle
import org.jetbrains.compose.web.css.backgroundColor
import org.jetbrains.compose.web.css.borderRadius
import org.jetbrains.compose.web.css.display
import org.jetbrains.compose.web.css.gap
import org.jetbrains.compose.web.css.gridTemplateColumns
import org.jetbrains.compose.web.css.gridTemplateRows
import org.jetbrains.compose.web.css.padding
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.Div
import ui.field.cell.Cell

@Composable
fun Field(
    fieldState: GameFlow = remember {
        GameFlow(GameImpl(FieldImpl(7, 6), 3, Player.Red))
    }
) {
    val length = fieldState.length
    val height = fieldState.height

    Div({
        with(FieldStyleSheet) {
            classes(field)
            applySizesStyles(length, height)
        }
    }) {
        val field by fieldState.fieldStateFlow.collectAsState()

        val coroutineScope = rememberCoroutineScope()

        field.forEach { row ->
            row.forEachIndexed { colIndex, col ->
                Cell(col) {
                    coroutineScope.launch {
                        fieldState.makeMove(colIndex)
                    }
                }
            }
        }
    }
}