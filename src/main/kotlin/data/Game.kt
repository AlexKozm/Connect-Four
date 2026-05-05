package data

interface Game {
    val gameState: GameState
    fun makeMove(columnNum: Int)
    val fieldState: List<List<CellState>>
}