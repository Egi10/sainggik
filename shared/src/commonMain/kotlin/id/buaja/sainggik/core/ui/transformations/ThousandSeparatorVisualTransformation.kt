@file:Suppress("DEPRECATION")

package id.buaja.sainggik.core.ui.transformations

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation

class ThousandSeparatorVisualTransformation(
    private val separator: Char = '.',
) : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val original = text.text
        if (original.length <= 3) {
            return TransformedText(
                text = text,
                offsetMapping = OffsetMapping.Identity,
            )
        }

        val length = original.length
        val formattedBuilder = StringBuilder(length + (length - 1) / 3)
        val originalToTransformed = IntArray(length + 1)
        val transformedToOriginal = IntArray(length + (length - 1) / 3 + 1)
        var transformedIndex = 0

        for (i in 0 until length) {
            if (i > 0 && (length - i) % 3 == 0) {
                formattedBuilder.append(separator)
                transformedToOriginal[transformedIndex] = i
                transformedIndex++
            }
            originalToTransformed[i] = transformedIndex
            transformedToOriginal[transformedIndex] = i
            formattedBuilder.append(original[i])
            transformedIndex++
        }
        originalToTransformed[length] = transformedIndex
        transformedToOriginal[transformedIndex] = length

        val formatted = formattedBuilder.toString()

        return TransformedText(
            text = AnnotatedString(formatted),
            offsetMapping = object : OffsetMapping {
                override fun originalToTransformed(offset: Int): Int {
                    return originalToTransformed[offset.coerceIn(0, length)]
                }

                override fun transformedToOriginal(offset: Int): Int {
                    return transformedToOriginal[offset.coerceIn(0, formatted.length)]
                }
            },
        )
    }
}
