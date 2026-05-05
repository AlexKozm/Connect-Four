package data

sealed interface CellState {
    data object Empty : CellState
    data class Filled(val player: Player) : CellState
}