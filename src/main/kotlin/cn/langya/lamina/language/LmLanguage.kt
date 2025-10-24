package cn.langya.lamina.language

import com.intellij.lang.Language

object LmLanguage : Language("lm") {
    override fun getDisplayName(): String = "Lamina Language"
    override fun isCaseSensitive(): Boolean = true

    @JvmStatic
    private fun readResolve(): Any = LmLanguage
}
