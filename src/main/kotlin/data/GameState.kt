package data

sealed interface GameState {
    data class StepOf(val player: Player) : GameState, Iterator<StepOf> {
        override fun next() = copy(player = player.next())
        override fun hasNext() = true
    }
    data class WonOf(val player: Player) : GameState
    data object Draw : GameState
}