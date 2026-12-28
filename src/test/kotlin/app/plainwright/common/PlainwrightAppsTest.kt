package app.plainwright.common

import org.junit.Assert.assertEquals
import org.junit.Test

class PlainwrightAppsTest {
    @Test fun twelveAppsInThreeWaves() {
        assertEquals(12, PLAINWRIGHT_APPS.size)
        assertEquals(listOf(4, 4, 4), (1..3).map { w -> PLAINWRIGHT_APPS.count { it.wave == w } })
    }

    @Test fun onlyReleasedAppsHaveADownload() {
        assertEquals(
            listOf("ScanWright", "PageWright", "NoteWright", "TaskWright", "PhotoWright", "LightWright", "DesignWright", "FocusWright"),
            PLAINWRIGHT_APPS.filter { it.released }.map { it.name },
        )
    }

    @Test fun everyAppHasItsOwnPage() {
        assertEquals("https://plainwright.app/notewright", PLAINWRIGHT_APPS.first { it.name == "NoteWright" }.page)
        assertEquals(PLAINWRIGHT_APPS.size, PLAINWRIGHT_APPS.map { it.page }.toSet().size)
    }

    @Test fun packageIdsAreUnique() {
        assertEquals(PLAINWRIGHT_APPS.size, PLAINWRIGHT_APPS.map { it.packageId }.toSet().size)
    }
}
