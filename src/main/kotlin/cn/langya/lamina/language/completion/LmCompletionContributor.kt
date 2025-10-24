package cn.langya.lamina.language.completion

import com.intellij.codeInsight.completion.*
import com.intellij.codeInsight.lookup.LookupElementBuilder
import com.intellij.patterns.PlatformPatterns
import com.intellij.util.ProcessingContext

class LmCompletionContributor : CompletionContributor() {
    init {
        extend(
            CompletionType.BASIC,
            PlatformPatterns.psiElement(),
            object : CompletionProvider<CompletionParameters>() {
                override fun addCompletions(
                    parameters: CompletionParameters,
                    context: ProcessingContext,
                    result: CompletionResultSet
                ) {
                    // 关键字补全
                    KEYWORDS.forEach { keyword ->
                        val presentation = when (keyword) {
                            "var" -> "var name = value"
                            "func" -> "func name() { }"
                            "if" -> "if (condition) { }"
                            "while" -> "while (condition) { }"
                            else -> keyword
                        }

                        val insertion = when (keyword) {
                            "var" -> "$keyword "
                            "func" -> "$keyword "
                            "if" -> "$keyword () {\n    \n}"
                            "while" -> "$keyword () {\n    \n}"
                            else -> keyword
                        }

                        result.addElement(
                            LookupElementBuilder.create(insertion)
                                .withPresentableText(keyword)
                                .withLookupString(keyword)
                                .withBoldness(true)
                                .withTypeText("keyword")
                                .withTailText(if (keyword == presentation) "" else " $presentation", true)
                        )
                    }

                    // 函数补全
                    FUNCTIONS.forEach { (name, type) ->
                        result.addElement(
                            LookupElementBuilder.create(name)
                                .withTypeText(type)
                                .withInsertHandler { ctx, _ ->
                                    if (ctx.completionChar == '\t' || ctx.completionChar == ' ') {
                                        ctx.document.insertString(ctx.selectionEndOffset, "()")
                                        ctx.editor.caretModel.moveToOffset(ctx.selectionEndOffset - 1)
                                    }
                                }
                        )
                    }
                }
            }
        )
    }

}

private val KEYWORDS = setOf(
    "if", "else", "while", "do",
    "var", "func", "return"
)

private val FUNCTIONS = mapOf(
    "print" to "void",
    "input" to "string",
    "len" to "number",
    "toString" to "string",
    "toNumber" to "number",
    "toBoolean" to "boolean",
    // Math functions
    "dot" to "number",
    "cross" to "vector",
    "norm" to "number"
)