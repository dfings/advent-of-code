#!/usr/bin/env kotlinr

val IS_AT = " is at "
val IS_BETWEEN = " is between "

data class Point(val x: Int, val y: Int)
operator fun Point.plus(other: Point) = Point(x + other.x, y + other.y)
operator fun Point.minus(other: Point) = Point(x - other.x, y - other.y)

sealed interface Instruction {
    val id: String
}

data class Location(override val id: String, val point: Point) : Instruction

data class Offset(override val id: String, val delta: Point, val from: String) : Instruction

data class Between(override val id: String, val a: String, val b: String): Instruction

fun parse(line: String): Instruction = when {
    IS_AT in line -> {
        val (a, b) = line.substringAfter(IS_AT).split(",")
        Location(line.substringBefore(IS_AT), Point(a.toInt(), b.toInt()))
    }
    IS_BETWEEN in line -> {
        val (a, b) = line.substringAfter(IS_BETWEEN).split(" and ")
        Between(line.substringBefore(IS_BETWEEN), a, b)
    }
    else -> {
        val from = line.substringAfter(" from ")
        val (a, b) = line.substringAfter(" is ").substringBefore(" from").split(",")
        Offset(line.substringBefore(" is "), Point(a.toInt(), b.toInt()), from)
    }
}

val memoizedPoints = mutableMapOf<String, Point>()

fun getPoint(id: String, instructions: Map<String, Instruction>): Point = memoizedPoints.getOrPut(id) {
    val instruction = instructions.getValue(id)
    when (instruction) {
        is Location -> instruction.point
        is Offset -> getPoint(instruction.from, instructions) + instruction.delta
        is Between -> {
            val a = getPoint(instruction.a, instructions)
            val b = getPoint(instruction.b, instructions)
            Point((a.x + b.x) / 2, (a.y + b.y) / 2)
        }
    }
}


fun solve(lines: List<String>) {
    val instructions = lines.map { parse(it) }.associateBy { it.id }
    val p = getPoint("SHOVEL", instructions)
    println("${p.x},${p.y}")
}

solve(java.io.File(args[0]).readLines())
