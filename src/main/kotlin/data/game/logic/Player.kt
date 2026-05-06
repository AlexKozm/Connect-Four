package data.game.logic

enum class Player : Iterator<Player> {
    Yellow, Red;

    override fun next() = when (this) {
        Yellow -> Red
        Red -> Yellow
    }
    override fun hasNext() = true
}
