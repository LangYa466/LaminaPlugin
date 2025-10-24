package cn.langya.lamina.language

import com.intellij.lang.BracePair
import com.intellij.lang.PairedBraceMatcher
import com.intellij.psi.PsiFile
import com.intellij.psi.tree.IElementType

class LmBraceMatcher : PairedBraceMatcher {
    override fun getPairs(): Array<BracePair> = PAIRS

    override fun isPairedBracesAllowedBeforeType(lbraceType: IElementType, next: IElementType?): Boolean = true

    override fun getCodeConstructStart(file: PsiFile, openingBraceOffset: Int): Int = openingBraceOffset

}

private val PAIRS = arrayOf(
    BracePair(LmTypes.LPAREN, LmTypes.RPAREN, true),  // () pairs
    BracePair(LmTypes.LBRACE, LmTypes.RBRACE, true)   // {} pairs
)