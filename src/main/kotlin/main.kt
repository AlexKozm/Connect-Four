import androidx.compose.runtime.*
import data.StateSaver
import data.game.logic.FieldImpl
import data.game.logic.GameFlow
import data.game.logic.GameImpl
import data.game.logic.GameState
import data.game.logic.Player
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.renderComposable
import ui.field.Field
import ui.menu.Menu
import ui.core.AppStylesheet
import ui.core.Screen
import ui.menu.GameOverOverlay
import ui.menu.GameSettings
import ui.menu.MenuStyleSheet


fun main() {
    renderComposable(rootElementId = "root") {
        Style(AppStylesheet)
        Body()
    }
}

@Composable
fun Body() {
    var screenState by remember { mutableStateOf<Screen>(Screen.Menu) }
    when (val screen = screenState) {
        Screen.Menu -> Menu(
            GameSettings(),
            { gameSettings -> screenState = Screen.Game(gameSettings) }
        )
        is Screen.Game -> {
            val game = remember {
                GameFlow(
                    StateSaver.getGameState() ?:
                    GameImpl(
                        FieldImpl(screen.gameSettings.length, screen.gameSettings.height),
                        screen.gameSettings.winLength,
                        Player.Red
                    )
                )
            }
            val gameState = game.gameStateFlow.collectAsState().value
            Field(game)
            Button(attrs = {
                classes(MenuStyleSheet.startButton)
                style {
                    property("display", "block")
                    property("margin", "24px auto 0 auto")
                    marginTop(24.px)
                }
                onClick {
                    screenState = Screen.Menu
                    StateSaver.clearGameState()
                }
            }) { Text("Back to menu") }
            if (gameState is GameState.Ended) {
                GameOverOverlay(gameState, onBackToMenu = {
                    screenState = Screen.Menu
                    StateSaver.clearGameState()
                })
            }
        }
    }
}