#!/usr/bin/env kotlinr

val waypoints = "roygbv"

fun distance(start: Char, end: Char): Int {
    val startIndex = waypoints.indexOf(start)
    val endIndex = waypoints.indexOf(end)
    return endIndex + (if (endIndex > startIndex) 0 else waypoints.length) - startIndex
}

fun part1(instructions: String): Int {
    var current = instructions[0]
    var steps = 0
    for (next in instructions.drop(1)) {
        steps += distance(current, next)
        current = next
    }
    return steps
}

fun part2(instructions: String): Int {
    val counts = instructions.groupingBy { it }.eachCount().toMutableMap()
    var current = 'r'
    var steps = 0
    while (!counts.isEmpty()) {
        val next = counts.entries.maxBy { distance(current, it.key) }
        steps += distance(current, next.key) + (next.value - 1) * waypoints.length
        current = next.key
        counts.remove(current)
    }
    return steps
}

fun solve(lines: List<String>) {
    println(part1(lines[0]))
    println(part2(lines[0]))
}

solve(java.io.File(args[0]).readLines())
