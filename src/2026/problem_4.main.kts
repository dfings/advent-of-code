#!/usr/bin/env kotlinr
fun areCompatible(chunks: List<String>): Boolean =
    chunks[0].indices.all { i ->
        val symbols = chunks.map { it.getOrElse(i) { '?' } }.toSet()
        symbols.size == 1 || (symbols.size == 2 && '?' in symbols)
    }

fun getBarcodeLength(target: String): Int =
    (1..target.length).first { size ->
        areCompatible(target.chunked(size))
    }

fun solve(lines: List<String>) {
    println(lines.sumBy { getBarcodeLength(it) })
    println(getBarcodeLength(lines.joinToString("")))
}

solve(java.io.File(args[0]).readLines())
