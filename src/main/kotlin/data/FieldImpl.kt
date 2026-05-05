package data

import kotlinx.coroutines.flow.MutableStateFlow

class FieldImpl(
    val length: Int,
    val heigh: Int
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

    private val data: MutableList<MutableList<CellState>> =
        MutableList(heigh) { MutableList(length) { CellState.Empty } }

    override operator fun set(columnNum: Int, value: Player): Field.SetResult {
        if (columnNum > length || CellState.Empty !in column(columnNum)) return Field.SetResult.Impossible
        val y = lowestEmptyCellIndex(columnNum)
        data[y][columnNum] = CellState.Filled(value)
        return testWinCondition()?.let { player -> Field.SetResult.Won(player) } ?: Field.SetResult.Success
    }

    private fun testWinCondition(): Player? {
        return null
        TODO("Not implemented")
    }

    private fun lowestEmptyCellIndex(columnNum: Int) = column(columnNum).indexOfLast { it == CellState.Empty}

    private fun column(num: Int) = data.map { it[num] }
}












