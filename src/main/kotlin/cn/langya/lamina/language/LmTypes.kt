package cn.langya.lamina.language

object LmTypes {
    // Keywords
    val FUNC = LmTokenType("FUNC")
    val VAR = LmTokenType("VAR")
    val WHILE = LmTokenType("WHILE")
    val IF = LmTokenType("IF")
    val ELSE = LmTokenType("ELSE")
    val RETURN = LmTokenType("RETURN")
    val PRINT = LmTokenType("PRINT")
    val INPUT = LmTokenType("INPUT")

    // Math Functions
    val DOT = LmTokenType("DOT")
    val CROSS = LmTokenType("CROSS")
    val NORM = LmTokenType("NORM")

    // Basic types
    val COMMENT = LmTokenType("COMMENT")
    val IDENTIFIER = LmTokenType("IDENTIFIER")
    val STRING = LmTokenType("STRING")
    val NUMBER = LmTokenType("NUMBER")

    // Operators
    val PLUS = LmTokenType("PLUS")          // +
    val MINUS = LmTokenType("MINUS")        // -
    val MULTIPLY = LmTokenType("MULTIPLY")  // *
    val DIVIDE = LmTokenType("DIVIDE")      // /
    val ASSIGN = LmTokenType("ASSIGN")      // =
    val NOT_EQUALS = LmTokenType("NOT_EQUALS")  // !=
    val EQUALS = LmTokenType("EQUALS")      // ==

    // Punctuation
    val LPAREN = LmTokenType("LPAREN")     // (
    val RPAREN = LmTokenType("RPAREN")     // )
    val LBRACE = LmTokenType("LBRACE")     // {
    val RBRACE = LmTokenType("RBRACE")     // }
    val LBRACKET = LmTokenType("LBRACKET") // [
    val RBRACKET = LmTokenType("RBRACKET") // ]
    val SEMICOLON = LmTokenType("SEMICOLON")
    val COMMA = LmTokenType("COMMA")

    // Token Sets
    val KEYWORDS = setOf(FUNC, VAR, WHILE, IF, ELSE, RETURN)
    val BUILT_IN_FUNCTIONS = setOf(PRINT, INPUT, DOT, CROSS, NORM)
    val OPERATORS = setOf(PLUS, MINUS, MULTIPLY, DIVIDE, ASSIGN, NOT_EQUALS, EQUALS)
    val BRACES = setOf(LPAREN, RPAREN, LBRACE, RBRACE, LBRACKET, RBRACKET)
    val PUNCTUATION = setOf(SEMICOLON, COMMA)
}
