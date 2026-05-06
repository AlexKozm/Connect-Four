package ui.core

import org.jetbrains.compose.web.css.CSSRulesHolderState
import org.jetbrains.compose.web.css.StyleSheet

private val AppStylesheetHolder = CSSRulesHolderState()
object AppStylesheet : AppStyleSheetEntry()
open class AppStyleSheetEntry : StyleSheet(AppStylesheetHolder)


