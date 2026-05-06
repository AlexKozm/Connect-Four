package ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import data.GameState
import org.jetbrains.compose.web.attributes.InputType
import org.jetbrains.compose.web.attributes.max
import org.jetbrains.compose.web.attributes.min
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.Input
import org.jetbrains.compose.web.dom.Label
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Text
import org.w3c.dom.HTMLInputElement
import ui.menu.MenuStyleSheet

@Composable
fun Menu() {

}

data class GameSettings(
    val width: Int = 7,
    val height: Int = 6,
    val winLength: Int = 4
) {
    val isValid: Boolean
        get() = width >= winLength && height >= winLength && winLength >= 2
}

enum class Screen { Menu, Game }




@Composable
fun GameOverOverlay(
    state: GameState.Ended,
    onBackToMenu: () -> Unit
) {
    Div(attrs = { classes(MenuStyleSheet.overlay) }) {
        Div(attrs = { classes(MenuStyleSheet.overlayContent) }) {
            H1 {
                Text(
                    when (state) {
                        is GameState.Ended.WinOf -> "${state.player.name} won!"
                        is GameState.Ended.Draw -> "Draw!"
                    }
                )
            }
            Div(attrs = { classes(MenuStyleSheet.overlayAction) }) {
                Button(attrs = { onClick { onBackToMenu() } }) { Text("Back to menu") }
            }
        }
    }
}