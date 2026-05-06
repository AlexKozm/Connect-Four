package data.game.logic

class FieldImpl(
    override val length: Int,
    override val height: Int,
    private val data: MutableList<MutableList<CellState>> =
        MutableList(height) { MutableList(length) { CellState.Empty } }
) : Field {
    /**
     * ```
     *  0
     *  ##======> inner list
     *  ||
     *  ||
     *  \/
     *  outer list
     *  ```
     */
    override val state: List<List<CellState>> get() = data.map { it.toList() }


    override operator fun set(columnNum: Int, value: Player): Field.SetResult {
        if (columnNum > length || CellState.Empty !in column(columnNum)) return Field.SetResult.Impossible
        val y = lowestEmptyCellIndex(columnNum)
        data[y][columnNum] = CellState.Filled(value)
        return Field.SetResult.Success
    }

    private fun lowestEmptyCellIndex(columnNum: Int) = column(columnNum).indexOfLast { it == CellState.Empty}

    fun column(num: Int) = data.map { it[num] }
}












