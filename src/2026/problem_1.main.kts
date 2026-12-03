#!/usr/bin/env kotlinr

fun solve(lines: List<String>) {
    val ids = lines.groupBy { it }.entries.sortedBy { -it.value.size }.map { it.key.toInt() }
    println(ids.take(3).reduce(Int::times))
    println(ids.takeLast(3).reduce(Int::times))
}

solve(java.io.File(args[0]).readLines())
