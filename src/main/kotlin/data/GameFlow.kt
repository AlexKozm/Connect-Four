package data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class GameFlow(
    private val game: Game
) {
    val length get() = game.length
    val height get() = game.height

    private val mutex = Mutex()

    private val gameState = MutableStateFlow(game.gameState)
    val gameStateFlow = gameState.asStateFlow()
    private val fieldState = MutableStateFlow(game.fieldState)
    val fieldStateFlow = fieldState.asStateFlow()

    suspend fun makeMove(columnNum: Int) = mutex.withLock {
        game.makeMove(columnNum)
        println(game.fieldState)
        gameState.value = game.gameState
        fieldState.value = game.fieldState
    }
}