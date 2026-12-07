#!/usr/bin/env kotlinr
fun parse(lines: List<String>): Map<String, Set<String>> {
    val output = mutableMapOf<String, MutableSet<String>>()
    for (line in lines) {
        val (from, toSet) = line.split("-")
        for (to in toSet.split(",")) {
            output.getOrPut(from) { mutableSetOf<String>() }.add(to)
            output.getOrPut(to) { mutableSetOf<String>() }.add(from)
        }
    }
    return output
}

fun findCenter(graph: Map<String, Set<String>>): String {
    val frontier = ArrayDeque(graph.entries.filter { it.value.size < 4 }.map { it.key })
    val seen = mutableSetOf<String>()
    seen.addAll(frontier)
    while (!frontier.isEmpty()) {
        val value = frontier.removeFirst()
        for (neighbor in graph.getValue(value).filter { seen.add(it) }) {
            frontier.add(neighbor)
        }
    }
    return seen.last()
}

fun solve(lines: List<String>) {
    val graph = parse(lines)
    println(findCenter(graph))
}

solve(java.io.File(args[0]).readLines())
