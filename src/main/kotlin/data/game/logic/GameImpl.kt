package data.game.logic

import kotlin.collections.map

class GameImpl(
    private val field: Field,
    override val winLength: Int,
    firstPlayer: Player
) : Game {
    override val length get() = field.length
    override val height get() = field.height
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
                    Field.SetResult.Success -> if (wasWinStep(columnNum, player)) GameState.Ended.WinOf(player)
                    else state.next()
                }
            }
            is GameState.Ended -> when (state) {
                is GameState.Ended.WinOf -> state
                GameState.Ended.Draw -> state
            }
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
        fun Sequence<Int>.lengthInDirection(direction: Pair<Int, Int>) = takeWhile { multiplier ->
            val (delX, delY) = (direction.first * multiplier) to (direction.second * multiplier)
            val cell = field.state.getOrNull(y + delY)?.getOrNull(x + delX)
            cell is CellState.Filled && cell.player == player
        }.count()

        return directions.any { direction ->
            val inOneDirection = generateSequence(1) { it + 1 }.lengthInDirection(direction)
            val inAnotherDirection = generateSequence(-1) { it - 1 }.lengthInDirection(direction)
            println(inOneDirection to inAnotherDirection)
            inOneDirection + 1 + inAnotherDirection >= winLength
        }
    }

}

