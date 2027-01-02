package app.plainwright.common

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

/** One app in the Plainwright family. */
data class PlainwrightApp(
    val name: String,
    val what: String,
    val packageId: String,
    val repo: String,
    val color: Color,
    val wave: Int,
    /** The white glyph on its icon. */
    @param:DrawableRes val glyph: Int,
    /** True once it can be downloaded. The others are still planned. */
    val released: Boolean = false,
) {
    /** Its page on the website, with the newest version and the download. */
    val page: String get() = "$PLAINWRIGHT_SITE/$repo"
}

const val PLAINWRIGHT_SITE = "https://plainwright.app"

/** All 12 apps, in the order the website and guide use. */
val PLAINWRIGHT_APPS: List<PlainwrightApp> = listOf(
    PlainwrightApp("ScanWright", "Document scanner", "app.plainwright.scan", "scanwright", Color(0xFF0D9488), 1, R.drawable.pw_app_scan, released = true),
    PlainwrightApp("PageWright", "PDF reader and editor", "app.plainwright.page", "pagewright", Color(0xFFDC2626), 1, R.drawable.pw_app_page, released = true),
    PlainwrightApp("NoteWright", "Notes and checklists", "app.plainwright.note", "notewright", Color(0xFF65A30D), 1, R.drawable.pw_app_note, released = true),
    PlainwrightApp("TaskWright", "To-do list and planner", "app.plainwright.task", "taskwright", Color(0xFF4F46E5), 1, R.drawable.pw_app_task, released = true),
    PlainwrightApp("PhotoWright", "Photo editor", "app.plainwright.photo", "photowright", Color(0xFF0284C7), 2, R.drawable.pw_app_photo, released = true),
    PlainwrightApp("LightWright", "Photo colour and light", "app.plainwright.light", "lightwright", Color(0xFF92603A), 2, R.drawable.pw_app_light, released = true),
    PlainwrightApp("DesignWright", "Posters and social graphics", "app.plainwright.design", "designwright", Color(0xFF7C3AED), 2, R.drawable.pw_app_design, released = true),
    PlainwrightApp("FocusWright", "Focus timer", "app.plainwright.focus", "focuswright", Color(0xFFEA580C), 2, R.drawable.pw_app_focus, released = true),
    PlainwrightApp("DocWright", "Word processor", "app.plainwright.doc", "docwright", Color(0xFF2563EB), 3, R.drawable.pw_app_doc),
    PlainwrightApp("GridWright", "Spreadsheets", "app.plainwright.grid", "gridwright", Color(0xFF15803D), 3, R.drawable.pw_app_grid),
    PlainwrightApp("DeckWright", "Slides and presentations", "app.plainwright.deck", "deckwright", Color(0xFFDB2777), 3, R.drawable.pw_app_deck),
    PlainwrightApp("FilmWright", "Video editor", "app.plainwright.film", "filmwright", Color(0xFFC026D3), 3, R.drawable.pw_app_film),
)
