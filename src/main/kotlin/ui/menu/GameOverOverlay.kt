package ui.menu

import androidx.compose.runtime.Composable
import data.game.logic.GameState
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.Text

@Composable
fun GameOverOverlay(
    state: GameState.Ended,
    onBackToMenu: () -> Unit
) {
    Div(attrs = { classes(GameOverOverlayStyleSheet.overlay) }) {
        Div(attrs = { classes(GameOverOverlayStyleSheet.overlayContent) }) {
            H1 {
                Text(
                    when (state) {
                        is GameState.Ended.WinOf -> "${state.player.name} won!"
                        is GameState.Ended.Draw -> "Draw!"
                    }
                )
            }
            Div(attrs = { classes(GameOverOverlayStyleSheet.overlayAction) }) {
                Button(attrs = { onClick { onBackToMenu() } }) { Text("Back to menu") }
            }
        }
    }
}