package ui.menu

import androidx.compose.runtime.Composable
import org.jetbrains.compose.web.attributes.InputType
import org.jetbrains.compose.web.attributes.max
import org.jetbrains.compose.web.attributes.min
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Input
import org.jetbrains.compose.web.dom.Label
import org.jetbrains.compose.web.dom.Text

@Composable
fun TextField(label: String, value: Int, onUpdate: (Int) -> Unit) {
    Div(attrs = { classes(TextFieldStyleSheet.settingsInput) }) {
        Label { Text(label) }
        Input(type = InputType.Number) {
            value(value.toString())
            min(2.toString())
            max(20.toString())
            onInput { event ->
                val v = event.target.value.toIntOrNull() ?: 0
                onUpdate(v.coerceAtLeast(2))
            }
        }
    }
}