package pl.powernap.studio

import java.util.Locale
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RestoredLanguageTest {
    private fun outdated(screen: String, expected: String) =
        RestoredLanguage.outdated(Locale.forLanguageTag(screen), Locale.forLanguageTag(expected))

    @Test
    fun screenInThePreviousLanguageIsOutdated() {
        assertTrue(outdated("pl-PL", "en-US"))
        assertTrue(outdated("en-US", "pl"))
    }

    @Test
    fun screenInTheChosenLanguageStays() {
        assertFalse(outdated("pl", "pl"))
        assertFalse(outdated("en-US-u-fw-mon", "en-US"))
        assertFalse(RestoredLanguage.outdated(null, Locale.ENGLISH))
        assertFalse(RestoredLanguage.outdated(Locale.ENGLISH, null))
    }
}
