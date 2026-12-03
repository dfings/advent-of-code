#!/usr/bin/env kotlinr

data class Point(val x: Int, val y: Int)

class Graph(val points: List<Point>) {
    private val pointSet = points.toSet()
    operator fun contains(p: Point) = p in pointSet
}

fun solve(graph: Graph, allowTilt: Boolean): Int {
    var squares = 0
    for (p1 in graph.points) {
        val candidates = graph.points.filter { p2 ->
            p2.x > p1.x && (p2.y == p1.y || (allowTilt && p2.y > p1.y)) 
        }
        squares += candidates.count { p2 ->
            val xOffset = p2.x - p1.x
            val yOffset = p2.y - p1.y
            val p3 = Point(p1.x - yOffset, p1.y + xOffset)
            val p4 = Point(p2.x - yOffset, p2.y + xOffset)
            p3 in graph && p4 in graph
        }
    }
    return squares
}

fun solve(lines: List<String>) {
    val points = lines.flatMapIndexed { y, line -> 
        line.mapIndexedNotNull { x, char -> 
            if (char == '#') Point(x, y) else null 
        } 
    }
    val graph = Graph(points)
    println(solve(graph, false))
    println(solve(graph, true))
}

solve(java.io.File(args[0]).readLines())
