package data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class Game(
    private val field: FieldImpl,
    firstPlayer: Player
) {
    private val gameState = MutableStateFlow<GameState>(GameState.StepOf(firstPlayer))
    val gameStateFlow = gameState.asStateFlow()

    private val fieldState = MutableStateFlow(field.state)
    val fieldStateFlow = fieldState.asStateFlow()

    operator fun set(columnNum: Int, player: Player) {
        gameState.update { state ->
            when (state) {
                is GameState.StepOf -> {
                    val res = field.set(columnNum, player)
                    fieldState.value = field.state
                    when (res) {
                        Field.SetResult.Impossible -> state
                        Field.SetResult.Success -> state.player.next()
                        is Field.SetResult.Won -> GameState.WonOf(player)
                    }
                    state
                }
                is GameState.WonOf -> state
            }
        }
    }
}

sealed interface GameState {
    data class StepOf(val player: Player) : GameState
    data class WonOf(val player: Player) : GameState
}