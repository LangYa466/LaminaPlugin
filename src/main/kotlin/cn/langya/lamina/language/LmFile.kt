package cn.langya.lamina.language

import com.intellij.extapi.psi.PsiFileBase
import com.intellij.openapi.fileTypes.FileType
import com.intellij.psi.FileViewProvider

class LmFile(viewProvider: FileViewProvider) : PsiFileBase(viewProvider, LmLanguage) {
    override fun getFileType(): FileType = LmFileType

    override fun toString(): String = "Lamina File"
}
