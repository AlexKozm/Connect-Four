package data.game.logic

interface Field {
    val state: List<List<CellState>>
    val length: Int
    val height: Int
    operator fun set(columnNum: Int, value: Player): SetResult

    sealed interface SetResult {
        data object Success : SetResult
        data object Impossible : SetResult
    }
}