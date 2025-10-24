package cn.langya.lamina.language

import com.intellij.lexer.FlexAdapter
import com.intellij.lexer.FlexLexer
import com.intellij.psi.tree.IElementType
import com.intellij.psi.TokenType

class LmLexer : FlexLexer {
    private var buffer: CharSequence = ""
    private var tokenStart: Int = 0
    private var tokenEnd: Int = 0
    private var currentState: Int = INITIAL_STATE

    private val keywords = mapOf(
        "func" to LmTypes.FUNC,
        "var" to LmTypes.VAR,
        "while" to LmTypes.WHILE,
        "if" to LmTypes.IF,
        "else" to LmTypes.ELSE,
        "return" to LmTypes.RETURN,
        "print" to LmTypes.PRINT,
        "input" to LmTypes.INPUT,
        "dot" to LmTypes.DOT,
        "cross" to LmTypes.CROSS,
        "norm" to LmTypes.NORM
    )

    override fun yystate(): Int = currentState

    override fun yybegin(state: Int) {
        currentState = state
    }

    override fun getTokenStart(): Int = tokenStart

    override fun getTokenEnd(): Int = tokenEnd

    override fun reset(buffer: CharSequence, start: Int, end: Int, initialState: Int) {
        this.buffer = buffer
        this.tokenStart = start
        this.tokenEnd = start
        this.currentState = initialState
    }

    override fun advance(): IElementType? {
        tokenStart = tokenEnd

        if (tokenStart >= buffer.length) {
            return null
        }

        val c = buffer[tokenStart]
        return when {
            c.isWhitespace() -> {
                while (tokenEnd < buffer.length && buffer[tokenEnd].isWhitespace()) {
                    tokenEnd++
                }
                TokenType.WHITE_SPACE
            }

            c == '/' && tokenEnd + 1 < buffer.length && buffer[tokenEnd + 1] == '/' -> {
                tokenEnd += 2
                while (tokenEnd < buffer.length && buffer[tokenEnd] != '\n') {
                    tokenEnd++
                }
                LmTypes.COMMENT
            }

            c.isJavaIdentifierStart() || c == '_' -> {
                tokenEnd++
                while (tokenEnd < buffer.length &&
                       (buffer[tokenEnd].isJavaIdentifierPart() || buffer[tokenEnd] == '_')) {
                    tokenEnd++
                }
                val text = buffer.subSequence(tokenStart, tokenEnd).toString()
                keywords[text] ?: LmTypes.IDENTIFIER
            }

            c.isDigit() -> {
                tokenEnd++
                while (tokenEnd < buffer.length && buffer[tokenEnd].isDigit()) {
                    tokenEnd++
                }
                if (tokenEnd < buffer.length && buffer[tokenEnd] == '.') {
                    tokenEnd++
                    while (tokenEnd < buffer.length && buffer[tokenEnd].isDigit()) {
                        tokenEnd++
                    }
                }
                LmTypes.NUMBER
            }

            c == '"' -> {
                tokenEnd++
                while (tokenEnd < buffer.length && buffer[tokenEnd] != '"') {
                    if (buffer[tokenEnd] == '\\' && tokenEnd + 1 < buffer.length) {
                        tokenEnd += 2
                    } else {
                        tokenEnd++
                    }
                }
                if (tokenEnd < buffer.length) tokenEnd++
                LmTypes.STRING
            }

            c == '+' -> { tokenEnd++; LmTypes.PLUS }
            c == '-' -> { tokenEnd++; LmTypes.MINUS }
            c == '*' -> { tokenEnd++; LmTypes.MULTIPLY }
            c == '/' -> { tokenEnd++; LmTypes.DIVIDE }
            c == '=' -> {
                tokenEnd++
                if (tokenEnd < buffer.length && buffer[tokenEnd] == '=') {
                    tokenEnd++
                    LmTypes.EQUALS
                } else {
                    LmTypes.ASSIGN
                }
            }
            c == '!' -> {
                tokenEnd++
                if (tokenEnd < buffer.length && buffer[tokenEnd] == '=') {
                    tokenEnd++
                    LmTypes.NOT_EQUALS
                } else {
                    TokenType.BAD_CHARACTER
                }
            }
            c == '(' -> { tokenEnd++; LmTypes.LPAREN }
            c == ')' -> { tokenEnd++; LmTypes.RPAREN }
            c == '{' -> { tokenEnd++; LmTypes.LBRACE }
            c == '}' -> { tokenEnd++; LmTypes.RBRACE }
            c == '[' -> { tokenEnd++; LmTypes.LBRACKET }
            c == ']' -> { tokenEnd++; LmTypes.RBRACKET }
            c == ',' -> { tokenEnd++; LmTypes.COMMA }
            c == ';' -> { tokenEnd++; LmTypes.SEMICOLON }

            else -> {
                tokenEnd++
                TokenType.BAD_CHARACTER
            }
        }
    }

    companion object {
        const val INITIAL_STATE = 0
    }
}
