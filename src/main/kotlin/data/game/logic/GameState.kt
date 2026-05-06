package data.game.logic

sealed interface GameState {
    data class StepOf(val player: Player) : GameState, Iterator<StepOf> {
        override fun next() = copy(player = player.next())
        override fun hasNext() = true
    }

    sealed interface Ended : GameState {
        data class WinOf(val player: Player) : Ended
        data object Draw : Ended
    }
}