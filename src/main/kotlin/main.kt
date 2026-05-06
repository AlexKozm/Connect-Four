import androidx.compose.runtime.*
import data.*
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Style
import org.jetbrains.compose.web.renderComposable
import ui.*
import ui.field.Field
import ui.menu.Menu
import ui.core.AppStylesheet


fun main() {
    renderComposable(rootElementId = "root") {
        Style(AppStylesheet)
        Style {
            "body" {
                display(DisplayStyle.Flex)
                justifyContent(JustifyContent.Center)
                alignItems(AlignItems.Center)
                minHeight(100.vh)
                margin(0.px)
                backgroundColor(Color("#f1f5f9"))
            }
            "overlay" {
                position(Position.Absolute)
                top(0.px)
                left(0.px)
                right(0.px)
                bottom(0.px)
                backgroundColor(rgba(0, 0, 0, 0.6))
                display(DisplayStyle.Flex)
                alignItems(AlignItems.Center)
                justifyContent(JustifyContent.Center)
//                zIndex(10)
            }
        }
        Body()
    }
}

@Composable
fun Body() {
    var screen by remember { mutableStateOf(Screen.Menu) }
    var gameSettings by remember { mutableStateOf(GameSettings()) }

    when (screen) {
        Screen.Menu -> Menu(
            gameSettings,
            {
                gameSettings = it
                screen = Screen.Game
            }
        )
        Screen.Game -> {
            val game = remember { GameFlow(
                GameImpl(
                    FieldImpl(gameSettings.width, gameSettings.height),
                    gameSettings.winLength,
                    Player.Red
                )
            ) }
            val gameState = game.gameStateFlow.collectAsState().value
            Field(game)
            if (gameState is GameState.Ended) {
                GameOverOverlay(gameState, onBackToMenu = {screen = Screen.Menu})
            }
        }
    }
}

@Composable
fun initMenuStyles() {
    Style {
//        StyleSheet {
        className("menu").style {
            width(100.percent)
            display(DisplayStyle.Flex)
            flexDirection(FlexDirection.Column)
            alignItems(AlignItems.Center)
            gap(16.px)
            padding(24.px)
            backgroundColor(Color.white)
            borderRadius(16.px)
//               boxShadow(0.px, 4.px, 12.px, Color(0, 0, 0, 0.1))
            maxWidth(400.px)
//               margin(40.px.auto)
        }
//        ".menu" {
//            display(DisplayStyle.Flex)
//            flexDirection(FlexDirection.Column)
//            alignItems(AlignItems.Center)
//            gap(16.px)
//            padding(24.px)
//            backgroundColor(Color.white)
//            borderRadius(16.px)
////               boxShadow(0.px, 4.px, 12.px, Color(0, 0, 0, 0.1))
//            maxWidth(400.px)
////               margin(40.px.auto)
//        }
            ".input-group" {
                display(DisplayStyle.Flex)
                flexDirection(FlexDirection.Column)
                gap(4.px)
                width(100.percent)
            }
//            ".start-btn" {
//                padding(12.px, 24.px)
//                backgroundColor(Color("#1a56db"))
//                color(Color.white)
//                border(0.px)
//                borderRadius(8.px)
//                cursor("pointer")
//                fontWeight(600)
//                property("transition", "background 0.2s")
//                selector(":hover:not(:disabled)").style { backgroundColor(Color("#1e40af")) }
//                selector(":disabled").style {
//                    backgroundColor(Color("#9ca3af"))
//                    cursor("not-allowed")
//                }
//            }
//            ".error" {
//                color(Color("#dc2626"))
//                fontSize(14.px); margin(0.px)
//            }
//
//            ".overlay" {
//                position(Position.Absolute)
//                top(0.px)
//                left(0.px)
//                right(0.px)
//                bottom(0.px)
//                backgroundColor(rgba(0, 0, 0, 0.6))
//                display(DisplayStyle.Flex)
//                alignItems(AlignItems.Center)
//                justifyContent(JustifyContent.Center)
////                zIndex(10)
//            }
//            ".overlay-content" {
//                backgroundColor(Color.white)
//                padding(32.px)
//                borderRadius(16.px)
//                textAlign("center")
////                boxShadow(0.px, 8.px, 24.px, Color(0, 0, 0, 0.2))
//            }
//            ".overlay-actions" {
//                display(DisplayStyle.Flex)
//                gap(12.px)
//                justifyContent(JustifyContent.Center)
//                marginTop(24.px)
//            }
//        }
    }
}