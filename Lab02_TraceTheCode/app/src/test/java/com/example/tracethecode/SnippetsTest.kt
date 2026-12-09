package com.example.tracethecode

import org.junit.Assert.assertEquals
import org.junit.Test

// Checks the predicted outputs from ANSWERS.md against the real code.
class SnippetsTest {

    @Test
    fun snippetA_printsWeekFour() {
        assertEquals(listOf("CSC 403, week 4"), snippetA())
    }

    @Test
    fun snippetB_gradesAllFourScores() {
        assertEquals(listOf("95 -> A", "83 -> B", "70 -> C", "42 -> F"), snippetB())
    }

    @Test
    fun snippetC_stopsAtTheLastLine() {
        assertEquals(
            listOf("2", "null", "-1", "50", "CRASH: NullPointerException"),
            snippetC()
        )
    }

    @Test
    fun snippetD_onlyParsesRealNumbers() {
        assertEquals(
            listOf("'12' -> 12.0", "'3.5' -> 3.5", "'abc' -> not a number", "'' -> not a number"),
            snippetD()
        )
    }
}
