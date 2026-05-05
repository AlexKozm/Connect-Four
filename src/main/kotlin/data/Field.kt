package data

interface Field {
    val state: List<List<CellState>>
    operator fun set(columnNum: Int, value: Player): SetResult

    sealed interface SetResult {
        data object Success : SetResult
        data object Impossible : SetResult
        data class Won(val player: Player) : SetResult
    }
}