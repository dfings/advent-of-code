#!/usr/bin/env kotlinr
data class Point(val x: Int, val y: Int)

fun Set<Point>.hasSquare(p1: Point, p2: Point): Boolean {
    val xOffset = p2.x - p1.x
    val yOffset = p2.y - p1.y
    val p3 = Point(p1.x - yOffset, p1.y + xOffset)
    val p4 = Point(p2.x - yOffset, p2.y + xOffset)
    return contains(p3) && contains(p4)
}

fun countSquares(points: Set<Point>, yFilter: (Int, Int) -> Boolean): Int = points.sumBy { p1 ->
    points.count { p2 ->
        p1.x < p2.x && yFilter(p1.y, p2.y) && points.hasSquare(p1, p2)
    }
}

fun solve(lines: List<String>) {
    val points =
        lines
            .flatMapIndexed { y, line ->
                line.mapIndexedNotNull { x, char -> if (char == '#') Point(x, y) else null }
            }
            .toSet()
    println(countSquares(points) { y1, y2 -> y1 == y2 })
    println(countSquares(points) { y1, y2 -> y1 <= y2 })
}

solve(java.io.File(args[0]).readLines())
