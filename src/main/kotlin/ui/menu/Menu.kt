package ui.menu

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import org.jetbrains.compose.web.attributes.disabled
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Text

data class GameSettings(
    val length: Int = 7,
    val height: Int = 6,
    val winLength: Int = 4
) {
    val isValid: Boolean
        get() = length >= winLength && height >= winLength && winLength >= 2
}

@Composable
fun Menu(
    initialSettings: GameSettings = GameSettings(),
    onStart: (GameSettings) -> Unit
) {
    var settings by remember { mutableStateOf(initialSettings) }

    Div(attrs = { classes(MenuStyleSheet.menu) }) {
        H1 { Text("Connect Four Setups") }

        TextField("Field Width", settings.length) { settings = settings.copy(length = it) }
        TextField("Field Length", settings.height) { settings = settings.copy(height = it) }
        TextField("Length for the win", settings.winLength) { settings = settings.copy(winLength = it) }

        if (!settings.isValid) {
            P(attrs = { classes(MenuStyleSheet.error) }) {
                Text("Length for the win should be no more that fields smallest dimension and no less than 2")
            }
        }

        Button(
            attrs = {
                classes(MenuStyleSheet.startButton)
                if (!settings.isValid) disabled()
                onClick { if (settings.isValid) onStart(settings) }
            }
        ) { Text("Start") }
    }
}
