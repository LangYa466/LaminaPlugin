package cn.langya.lamina.language

import com.intellij.lexer.Lexer
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase
import com.intellij.psi.tree.IElementType

class LmSyntaxHighlighter : SyntaxHighlighterBase() {
    override fun getHighlightingLexer(): Lexer = LmLexerAdapter()

    override fun getTokenHighlights(tokenType: IElementType): Array<TextAttributesKey> {
        return when (tokenType) {
            in LmTypes.KEYWORDS -> KEYWORD_KEYS
            in LmTypes.OPERATORS -> OPERATOR_KEYS
            in LmTypes.BRACES -> BRACES_KEYS
            in LmTypes.PUNCTUATION -> PUNCTUATION_KEYS
            LmTypes.STRING -> STRING_KEYS
            LmTypes.NUMBER -> NUMBER_KEYS
            LmTypes.IDENTIFIER -> IDENTIFIER_KEYS
            LmTypes.COMMENT -> COMMENT_KEYS
            else -> EMPTY_KEYS
        }
    }

    companion object {
        val KEYWORD = TextAttributesKey.createTextAttributesKey(
            "LM_KEYWORD",
            DefaultLanguageHighlighterColors.KEYWORD
        )
        val IDENTIFIER = TextAttributesKey.createTextAttributesKey(
            "LM_IDENTIFIER",
            DefaultLanguageHighlighterColors.IDENTIFIER
        )
        val STRING = TextAttributesKey.createTextAttributesKey(
            "LM_STRING",
            DefaultLanguageHighlighterColors.STRING
        )
        val NUMBER = TextAttributesKey.createTextAttributesKey(
            "LM_NUMBER",
            DefaultLanguageHighlighterColors.NUMBER
        )
        val OPERATOR = TextAttributesKey.createTextAttributesKey(
            "LM_OPERATOR",
            DefaultLanguageHighlighterColors.OPERATION_SIGN
        )
        val BRACES = TextAttributesKey.createTextAttributesKey(
            "LM_BRACES",
            DefaultLanguageHighlighterColors.BRACES
        )
        val PUNCTUATION = TextAttributesKey.createTextAttributesKey(
            "LM_PUNCTUATION",
            DefaultLanguageHighlighterColors.COMMA
        )
        val COMMENT = TextAttributesKey.createTextAttributesKey(
            "LM_COMMENT",
            DefaultLanguageHighlighterColors.LINE_COMMENT
        )

        private val KEYWORD_KEYS = arrayOf(KEYWORD)
        private val IDENTIFIER_KEYS = arrayOf(IDENTIFIER)
        private val STRING_KEYS = arrayOf(STRING)
        private val NUMBER_KEYS = arrayOf(NUMBER)
        private val OPERATOR_KEYS = arrayOf(OPERATOR)
        private val BRACES_KEYS = arrayOf(BRACES)
        private val PUNCTUATION_KEYS = arrayOf(PUNCTUATION)
        private val COMMENT_KEYS = arrayOf(COMMENT)
        private val EMPTY_KEYS = emptyArray<TextAttributesKey>()
    }
}
