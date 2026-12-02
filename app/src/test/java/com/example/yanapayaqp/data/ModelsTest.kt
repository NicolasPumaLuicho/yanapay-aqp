package com.example.yanapayaqp.data

import org.junit.Assert.assertEquals
import org.junit.Test

class ModelsTest {

    private val text = LText("hola", "hello", "napaykullayki", "kamisaraki")

    @Test
    fun lText_getReturnsPerLanguageValue() {
        assertEquals("hola", text[Lang.ES])
        assertEquals("hello", text[Lang.EN])
        assertEquals("napaykullayki", text[Lang.QU])
        assertEquals("kamisaraki", text[Lang.AY])
    }

    @Test
    fun lText_allListsFourLanguagesInOrder() {
        assertEquals(listOf("hola", "hello", "napaykullayki", "kamisaraki"), text.all())
    }

    @Test
    fun lang_fromTagMapsKnownTags() {
        assertEquals(Lang.ES, Lang.fromTag("es"))
        assertEquals(Lang.EN, Lang.fromTag("en"))
        assertEquals(Lang.QU, Lang.fromTag("qu"))
        assertEquals(Lang.AY, Lang.fromTag("ay"))
    }

    @Test
    fun lang_fromTagFallsBackToSpanish() {
        assertEquals(Lang.ES, Lang.fromTag("fr"))
        assertEquals(Lang.ES, Lang.fromTag(null))
        assertEquals(Lang.ES, Lang.fromTag(""))
    }

    @Test
    fun themeMode_fromValueMapsKnownValues() {
        assertEquals(ThemeMode.SYSTEM, ThemeMode.fromValue("system"))
        assertEquals(ThemeMode.LIGHT, ThemeMode.fromValue("light"))
        assertEquals(ThemeMode.DARK, ThemeMode.fromValue("dark"))
        assertEquals(ThemeMode.SYSTEM, ThemeMode.fromValue("neon"))
        assertEquals(ThemeMode.SYSTEM, ThemeMode.fromValue(null))
    }
}
