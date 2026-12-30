package fr.univpau.queezer

import fr.univpau.queezer.manager.isSameAnswer
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AnswerMatcherTest {
    @Test
    fun ignoresAccents() {
        assertTrue(isSameAnswer("Été", "ete"))
        assertTrue(isSameAnswer("Été", "été"))
        assertTrue(isSameAnswer("Beyoncé", "beyonce"))
        assertTrue(isSameAnswer("Ça ira", "ca ira"))
        assertTrue(isSameAnswer("Cœur de pirate", "coeur de pirate"))
    }

    @Test
    fun ignoresCaseSpacesAndPunctuation() {
        assertTrue(isSameAnswer("Don't Stop Me Now", "dont stop me now"))
        assertTrue(isSameAnswer("AC/DC", " acdc "))
        assertTrue(isSameAnswer("Alright (Live)", "alright live"))
    }

    @Test
    fun rejectsWrongAnswers() {
        assertFalse(isSameAnswer("Été", "t"))
        assertFalse(isSameAnswer("Été", ""))
        assertFalse(isSameAnswer("Thriller", "thrille"))
    }

    @Test
    fun keepsNonLatinTitles() {
        assertTrue(isSameAnswer("夜に駆ける", "夜に駆ける"))
        assertFalse(isSameAnswer("夜に駆ける", "a"))
        assertFalse(isSameAnswer("夜に駆ける", "!"))
    }

    @Test
    fun comparesTitlesMadeOfSymbols() {
        assertTrue(isSameAnswer("÷", "÷"))
        assertFalse(isSameAnswer("÷", "!"))
        assertFalse(isSameAnswer("÷", ""))
    }
}
