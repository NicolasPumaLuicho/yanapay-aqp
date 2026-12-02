package com.example.yanapayaqp.data

import androidx.annotation.StringRes
import com.example.yanapayaqp.R

enum class Lang(val tag: String, @StringRes val labelRes: Int) {
    ES("es", R.string.lang_es),
    EN("en", R.string.lang_en),
    QU("qu", R.string.lang_qu),
    AY("ay", R.string.lang_ay);

    companion object {
        fun fromTag(tag: String?): Lang = entries.firstOrNull { it.tag == tag } ?: ES
    }
}

enum class ThemeMode(val value: String) {
    SYSTEM("system"), LIGHT("light"), DARK("dark");

    companion object {
        fun fromValue(value: String?): ThemeMode = entries.firstOrNull { it.value == value } ?: SYSTEM
    }
}

data class LText(val es: String, val en: String, val qu: String, val ay: String) {
    operator fun get(lang: Lang): String = when (lang) {
        Lang.ES -> es
        Lang.EN -> en
        Lang.QU -> qu
        Lang.AY -> ay
    }

    fun all(): List<String> = listOf(es, en, qu, ay)
}
