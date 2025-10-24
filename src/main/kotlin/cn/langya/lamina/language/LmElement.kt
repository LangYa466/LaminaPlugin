package cn.langya.lamina.language

import com.intellij.psi.PsiElement
import com.intellij.lang.ASTNode
import com.intellij.extapi.psi.ASTWrapperPsiElement

interface LmElement {
    companion object {
        fun createElement(node: ASTNode?): PsiElement {
            return ASTWrapperPsiElement(node!!)
        }
    }
}
