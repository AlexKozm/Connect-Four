package data

import data.game.logic.CellState
import data.game.logic.FieldImpl
import data.game.logic.Game
import data.game.logic.GameImpl
import data.game.logic.GameState
import data.game.logic.Player
import kotlinx.browser.localStorage
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.w3c.dom.get
import org.w3c.dom.set

object StateSaver {
    private const val KEY = "game-state"

    fun clearGameState() {
        localStorage.removeItem(KEY)
    }

    fun saveGameState(
        length: Int,
        height: Int,
        gameState: GameState.StepOf,
        winLength: Int,
        fieldState: List<List<CellState>>,
    ) {
        val data = SavedState(length, height, gameState.player, winLength, fieldState)
        val str = Json.encodeToString(data)
        localStorage[KEY] = str
    }

    fun getGameState(): Game? {
        val str = localStorage[KEY] ?: return null
        val savedState = Json.decodeFromString<SavedState>(str)
        return with(savedState) {
            GameImpl(
                FieldImpl(length, height, fieldState.map { it.toMutableList() }.toMutableList()),
                winLength,
                currentPlayer
            )
        }
    }
}

@Serializable
data class SavedState(
    val length: Int,
    val height: Int,
    val currentPlayer: Player,
    val winLength: Int,
    val fieldState: List<List<CellState>>
)



