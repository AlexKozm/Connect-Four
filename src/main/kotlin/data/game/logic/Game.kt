package data.game.logic

interface Game {
    val length: Int
    val height: Int
    val winLength: Int
    val gameState: GameState
    fun makeMove(columnNum: Int)
    val fieldState: List<List<CellState>>
}