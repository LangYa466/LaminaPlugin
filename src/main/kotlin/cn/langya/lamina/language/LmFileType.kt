package cn.langya.lamina.language

import com.intellij.icons.AllIcons
import com.intellij.openapi.fileTypes.LanguageFileType
import com.intellij.openapi.util.IconLoader
import javax.swing.Icon

object LmFileType : LanguageFileType(LmLanguage) {
    override fun getName(): String = "Lamina File"
    override fun getDescription(): String = "Lamina language file"
    override fun getDefaultExtension(): String = "lm"
    // override fun getIcon(): Icon = IconLoader.getIcon("/META-INF/pluginIcon.svg", LmFileType::class.java)
    // 用上面svg这个icon的width会很大很大
    override fun getIcon(): Icon = AllIcons.FileTypes.Custom
}
