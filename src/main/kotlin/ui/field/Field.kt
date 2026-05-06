package ui.field

import androidx.compose.runtime.*
import data.StateSaver
import data.game.logic.CellState
import data.game.logic.FieldImpl
import data.game.logic.GameFlow
import data.game.logic.GameImpl
import data.game.logic.GameState
import data.game.logic.Player
import kotlinx.browser.localStorage
import kotlinx.coroutines.launch
import org.jetbrains.compose.web.dom.Div
import org.w3c.dom.set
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
        LaunchedEffect(Unit) {
            fieldState.gameStateFlow.collect { gameState ->
                when (gameState) {
                    is GameState.Ended -> StateSaver.clearGameState()
                    is GameState.StepOf -> {
                        // not sure about atomicity
                        StateSaver.saveGameState(length, height, gameState, fieldState.winLength, field)
                    }
                }
            }
        }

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