package data

enum class Player {
    Yellow, Red;

    fun next() = when (this) {
        Yellow -> Red
        Red -> Yellow
    }
}
