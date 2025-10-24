package cn.langya.lamina.language

import com.intellij.lang.ASTNode
import com.intellij.lang.ParserDefinition
import com.intellij.lang.PsiParser
import com.intellij.lexer.Lexer
import com.intellij.openapi.project.Project
import com.intellij.psi.FileViewProvider
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.intellij.psi.TokenType
import com.intellij.psi.tree.IFileElementType
import com.intellij.psi.tree.TokenSet

class LmParserDefinition : ParserDefinition {
    override fun createLexer(project: Project?): Lexer = LmLexerAdapter()

    override fun createParser(project: Project?): PsiParser = LmParser()

    override fun getFileNodeType(): IFileElementType = FILE

    override fun getWhitespaceTokens(): TokenSet = WHITE_SPACES

    override fun getCommentTokens(): TokenSet = COMMENTS

    override fun getStringLiteralElements(): TokenSet = STRINGS

    override fun createElement(node: ASTNode?): PsiElement = LmElement.createElement(node)

    override fun createFile(viewProvider: FileViewProvider): PsiFile = LmFile(viewProvider)

}

val WHITE_SPACES = TokenSet.create(TokenType.WHITE_SPACE)
val COMMENTS = TokenSet.create(LmTypes.COMMENT)
val STRINGS = TokenSet.create(LmTypes.STRING)
val FILE = IFileElementType(LmLanguage)