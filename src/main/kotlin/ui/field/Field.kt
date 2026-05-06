package ui.field

import androidx.compose.runtime.*
import data.FieldImpl
import data.GameFlow
import data.GameImpl
import data.Player
import kotlinx.coroutines.launch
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