package com.example.tracethecode

// Each snippet from the "Trace the Code" class starter, rewritten so the
// output is collected in a list instead of printed. That way the app can
// show it on screen.

data class Snippet(
    val title: String,
    val code: String,
    val run: () -> List<String>
)

// Snippet A – the original does not compile: `course` is a val and line
// `course = "CSC 403"` tries to reassign it. Changing val to var fixes it.
fun snippetA(): List<String> {
    var course = "CSC 402"
    var week = 3

    week += 1
    course = "CSC 403"

    return listOf("$course, week $week")
}

fun grade(score: Int): String = when {
    score >= 90 -> "A"
    score >= 80 -> "B"
    score >= 70 -> "C"
    else -> "F"
}

fun snippetB(): List<String> {
    val out = mutableListOf<String>()
    val scores = listOf(95, 83, 70, 42)
    for (s in scores) {
        out.add("$s -> ${grade(s)}")
    }
    return out
}

// Snippet C – the last line throws a NullPointerException, so only four
// lines are printed before the crash.
fun snippetC(): List<String> {
    val out = mutableListOf<String>()
    val input: String? = "42"
    val missing: String? = null

    try {
        out.add("${input?.length}")
        out.add("${missing?.length}")
        out.add("${missing?.length ?: -1}")
        out.add("${input!!.toInt() + 8}")
        out.add("${missing!!.length}")
    } catch (e: NullPointerException) {
        out.add("CRASH: NullPointerException")
    }
    return out
}

fun snippetD(): List<String> {
    val out = mutableListOf<String>()
    val typedByUser = listOf("12", "3.5", "abc", "")

    for (raw in typedByUser) {
        val number = raw.toDoubleOrNull()
        out.add("'$raw' -> ${number ?: "not a number"}")
    }
    return out
}

val allSnippets = listOf(
    Snippet(
        title = "A – Will this even compile?",
        code = """
            var course = "CSC 402"   // was val
            var week = 3
            week += 1
            course = "CSC 403"
            println("${'$'}course, week ${'$'}week")
        """.trimIndent(),
        run = ::snippetA
    ),
    Snippet(
        title = "B – Predict the exact output",
        code = """
            val scores = listOf(95, 83, 70, 42)
            for (s in scores) {
                println("${'$'}s -> ${'$'}{grade(s)}")
            }
        """.trimIndent(),
        run = ::snippetB
    ),
    Snippet(
        title = "C – Including any crash",
        code = """
            val input: String? = "42"
            val missing: String? = null
            println(input?.length)
            println(missing?.length)
            println(missing?.length ?: -1)
            println(input!!.toInt() + 8)
            println(missing!!.length)
        """.trimIndent(),
        run = ::snippetC
    ),
    Snippet(
        title = "D – Connect it to a real app",
        code = """
            val typedByUser = listOf("12", "3.5", "abc", "")
            for (raw in typedByUser) {
                val number = raw.toDoubleOrNull()
                println("'${'$'}raw' -> ${'$'}{number ?: "not a number"}")
            }
        """.trimIndent(),
        run = ::snippetD
    )
)
