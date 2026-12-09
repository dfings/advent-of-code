#!/usr/bin/env kotlinr
fun solve(lines: List<String>) {
    val seed = lines[0].substringAfter("Seed: ")
    val passwordStart = lines[1].substringAfter("Password start: ").toInt()
    val passwordLength = lines[2].substringAfter("Password length: ").toInt()

    var extended = seed
    var cursor = 0
    while (extended.length < passwordStart + passwordLength) {
        extended = extended + extended.drop(cursor).take(cursor + 1).reversed()
        cursor += 1
    }
    println(extended.drop(passwordStart - 1).take(passwordLength))
}

solve(java.io.File(args[0]).readLines())
