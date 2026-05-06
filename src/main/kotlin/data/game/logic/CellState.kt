package data.game.logic

import kotlinx.serialization.Serializable

@Serializable
sealed interface CellState {
    @Serializable
    data object Empty : CellState
    @Serializable
    data class Filled(val player: Player) : CellState
}