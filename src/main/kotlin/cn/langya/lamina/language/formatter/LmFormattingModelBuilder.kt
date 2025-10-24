package cn.langya.lamina.language.formatter

import com.intellij.formatting.*
import com.intellij.psi.codeStyle.CodeStyleSettings
import com.intellij.psi.PsiFile
import com.intellij.openapi.util.TextRange
import com.intellij.psi.TokenType
import com.intellij.lang.ASTNode
import cn.langya.lamina.language.LmLanguage
import cn.langya.lamina.language.LmTypes

class LmFormattingModelBuilder : FormattingModelBuilder {
    override fun createModel(formattingContext: FormattingContext): FormattingModel {
        val codeStyleSettings = formattingContext.codeStyleSettings
        return FormattingModelProvider.createFormattingModelForPsiFile(
            formattingContext.containingFile,
            LmBlock(
                formattingContext.node,
                null,
                null,
                createSpaceBuilder(codeStyleSettings)
            ),
            codeStyleSettings
        )
    }

    private fun createSpaceBuilder(settings: CodeStyleSettings): SpacingBuilder {
        return SpacingBuilder(settings, LmLanguage)
            .around(LmTypes.ASSIGN).spaces(1)
            .around(LmTypes.PLUS).spaces(1)
            .around(LmTypes.MINUS).spaces(1)
            .around(LmTypes.MULTIPLY).spaces(1)
            .around(LmTypes.DIVIDE).spaces(1)
            .after(LmTypes.COMMA).spaces(1)
            .after(LmTypes.SEMICOLON).spaces(1)
            .before(LmTypes.LBRACE).spaces(1)
            .after(LmTypes.LBRACE).spaces(1)
            .before(LmTypes.RBRACE).spaces(1)
    }

    override fun getRangeAffectingIndent(file: PsiFile, offset: Int, element: ASTNode): TextRange? = null
}
