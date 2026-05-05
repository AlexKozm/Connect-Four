package data

import kotlin.collections.map

class GameImpl(
    private val field: FieldImpl,
    private val winLength: Int,
    firstPlayer: Player
) : Game {
    override var gameState: GameState = GameState.StepOf(firstPlayer)
        private set

    override fun makeMove(columnNum: Int) {
        val state = gameState
        gameState = when (state) {
            is GameState.StepOf -> {
                val player = state.player
                val res = field.set(columnNum, player)
                when (res) {
                    Field.SetResult.Impossible -> state
                    Field.SetResult.Success -> if (wasWinStep(columnNum, player)) GameState.WonOf(player)
                    else state.next()
                }
            }
            is GameState.WonOf -> state
            GameState.Draw -> state
        }
    }

    override val fieldState get() = field.state

    private fun wasWinStep(columnNum: Int, player: Player): Boolean {
        val y = highestFilledCellIndex(columnNum)
        return hasSameNear(y, columnNum, player)
    }

    private fun highestFilledCellIndex(columnNum: Int) =
        field.state.map { it[columnNum] }.indexOfFirst { it is CellState.Filled }

    private fun hasSameNear(y: Int, x: Int, player: Player): Boolean {
        val directions = listOf(0 to 1, 1 to 0, 1 to 1, 1 to -1)
        return directions.any { direction ->
            val multipliers = 0..< winLength
            multipliers.all { multiplier ->
                val (delX, delY) = (direction.first * multiplier) to (direction.second * multiplier)
                val cell = field.state.getOrNull(y + delY)?.getOrNull(x + delX)
                cell is CellState.Filled && cell.player == player
            }
        }
    }
}

