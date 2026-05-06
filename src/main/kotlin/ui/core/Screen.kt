package ui.core

import ui.menu.GameSettings

sealed interface Screen {
    data object Menu : Screen
    data class Game(val gameSettings: GameSettings) : Screen
}