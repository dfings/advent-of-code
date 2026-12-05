#!/usr/bin/env kotlinr

sealed interface Op {
    fun apply(input: String): String
}

data class Append(val v: Int) : Op {
    override fun apply(input: String) = if (input == "0") "$v" else "$input$v"
}

data class Multiply(val v: Int) : Op {
    override fun apply(input: String) = (input.toInt() * v).toString()
}

data class Divide(val v: Int) : Op {
    override fun apply(input: String) = (input.toInt() / v).toString()
}

data class Replace(val from: String, val to: String) : Op {
    override fun apply(input: String) = input.replace(from, to)
}

data object Oct : Op {
    override fun apply(input: String) = input.toInt().toString(8)
}

data object Backspace : Op {
    override fun apply(input: String) = if (input.length == 1) "0" else input.dropLast(1)
}

fun parse(code: String): Op = when {
    code == "oct" -> Oct
    code == "bksp" -> Backspace
    code.length == 1 -> Append(code.toInt())
    code[0] == '*' -> Multiply(code.drop(1).toInt())
    code[0] == '/' -> Divide(code.drop(1).toInt())
    else -> Replace(code[0].toString(), code[3].toString())
}

fun findAll(ops: List<Op>, limit: Int? = null): Set<String> {
    val frontier = java.util.ArrayDeque<Pair<String, Int>>()
    frontier.add("0" to 0)
    val seen = mutableSetOf<String>("0")
    while (!frontier.isEmpty()) {
        val (value, pressed) = frontier.removeFirst()
        val newValues = ops.map { it.apply(value) }.filter { it.length <= 4 && seen.add(it) }
        val newPressed = pressed + 1
        if (limit == null || newPressed < limit) {
            frontier.addAll(newValues.map { it to newPressed})
        }
    }
    return seen
}

fun solve(lines: List<String>) {
    val ops = lines[0].split(" ").map { parse(it.drop(1).dropLast(1)) }
    println(findAll(ops, limit=3).sumOf { it.toInt() })
    println(findAll(ops).sumOf { it.toInt() })
}

solve(java.io.File(args[0]).readLines())
