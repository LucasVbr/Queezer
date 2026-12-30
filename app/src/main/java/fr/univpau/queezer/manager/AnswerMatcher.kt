package fr.univpau.queezer.manager

import java.text.Normalizer
import java.util.Locale

private val COMBINING_MARKS = "\\p{M}+".toRegex()
private val NOT_LETTER_OR_DIGIT = "[^\\p{L}\\p{N}]".toRegex()

/**
 * Compares two answers without taking case, accents, spaces or punctuation into account.
 */
fun isSameAnswer(expected: String, answer: String): Boolean {
    return simplify(expected) == simplify(answer)
}

private fun simplify(input: String): String {
    val lowercase = input.trim().lowercase(Locale.ROOT)

    val simplified = Normalizer.normalize(lowercase, Normalizer.Form.NFD)
        .replace(COMBINING_MARKS, "")
        .replace("œ", "oe")
        .replace("æ", "ae")
        .replace("ø", "o")
        .replace("ß", "ss")
        .replace(NOT_LETTER_OR_DIGIT, "")

    // Some titles only contain symbols, such as "÷": compare them as they are
    return simplified.ifEmpty { lowercase }
}
