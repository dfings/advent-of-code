#!/usr/bin/env kotlinr

data class Point(val x: Int, val y: Int)

fun solve(points: Set<Point>, allowTilt: Boolean): Int {
    var squares = 0
    for (p1 in points) {
        val candidates = points.filter { p2 ->
            p2.x > p1.x && (p2.y == p1.y || (allowTilt && p2.y > p1.y)) 
        }
        squares += candidates.count { p2 ->
            val xOffset = p2.x - p1.x
            val yOffset = p2.y - p1.y
            val p3 = Point(p1.x - yOffset, p1.y + xOffset)
            val p4 = Point(p2.x - yOffset, p2.y + xOffset)
            p3 in points && p4 in points
        }
    }
    return squares
}

fun solve(lines: List<String>) {
    val points = lines.flatMapIndexed { y, line -> 
        line.mapIndexedNotNull { x, char -> 
            if (char == '#') Point(x, y) else null 
        } 
    }.toSet()
    println(solve(points, false))
    println(solve(points, true))
}

solve(java.io.File(args[0]).readLines())
