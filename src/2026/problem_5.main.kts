#!/usr/bin/env kotlinr

fun interface Button {
    fun apply(input: String): String
}

fun parse(code: String): Button = when {
    code == "oct" -> Button { it.toInt().toString(8) }
    code == "bksp" -> Button { if (it.length == 1) "0" else it.dropLast(1) }
    code.length == 1 -> Button { if (it == "0") code else "$it$code" }
    code[0] == '*' -> Button { (it.toInt() * code.drop(1).toInt()).toString() }
    code[0] == '/' -> Button { (it.toInt() / code.drop(1).toInt()).toString() }
    else -> Button { it.replace(code[0], code[3]) }
}

fun findAll(buttons: List<Button>, limit: Int? = null): Set<String> {
    val frontier = java.util.ArrayDeque<Pair<String, Int>>()
    frontier.add("0" to 0)
    val seen = mutableSetOf<String>("0")
    while (!frontier.isEmpty()) {
        val (value, pressed) = frontier.removeFirst()
        val newValues = buttons.map { it.apply(value) }.filter { it.length <= 4 && seen.add(it) }
        val newPressed = pressed + 1
        if (limit == null || newPressed < limit) {
            frontier.addAll(newValues.map { it to newPressed})
        }
    }
    return seen
}

fun solve(lines: List<String>) {
    val buttons = lines[0].split(" ").map { parse(it.drop(1).dropLast(1)) }
    println(findAll(buttons, limit=3).sumOf { it.toInt() })
    println(findAll(buttons).sumOf { it.toInt() })
}

solve(java.io.File(args[0]).readLines())
