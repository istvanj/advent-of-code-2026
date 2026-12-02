package dev.istvanjakab.aoc2026.day02

import dev.istvanjakab.aoc2026.checkResult
import dev.istvanjakab.aoc2026.readInputToString

private const val WAYPOINT_PATTERN = "roygbv"
private const val WAYPOINT_PATTERN_BASE_FOR_CALCULATION = WAYPOINT_PATTERN.plus(WAYPOINT_PATTERN)
private const val PART1_EXPECTED_EXAMPLE_RESULT = 16
private const val PART2_EXAMPLE_PROGRAM = "rybryb"
private const val PART2_EXPECTED_EXAMPLE_RESULT = 32

/**
 * [Description](https://adventofcode.com/2026/day/2)
 */
fun main() {
    val exampleProgram = readInputToString("Day02-example.txt")
    checkResult(PART1_EXPECTED_EXAMPLE_RESULT, part1(exampleProgram))
    val program = readInputToString("Day02.txt")
    println(part1(program))

    checkResult(PART2_EXPECTED_EXAMPLE_RESULT, part2(PART2_EXAMPLE_PROGRAM))
    println(part2(program))
}


private fun part1(program: String): Int = calculateDistance(program)

private fun part2(program: String): Int {
    val rearrangedProgram =
        program.toCharArray().sortedWith { ch, ch1 -> calculateWaypointValue(ch1).compareTo(calculateWaypointValue(ch)) }
    return calculateDistance(rearrangedProgram.joinToString(separator = ""))
}

private fun calculateDistance(program: String): Int =
    program.toCharArray()
        .toList()
        .windowed(2)
        .fold(0) { acc, chars -> calculateDistance(acc, chars) }

private fun calculateDistance(acc: Int, chars: List<Char>): Int {
    var distance = 0
    if (acc == 0) {
        distance += calculateDistance(listOf(WAYPOINT_PATTERN.first(), chars.first()))
    }
    distance += calculateDistance(chars)
    return acc + distance
}

private fun calculateDistance(chars: List<Char>): Int {
    val waypointsAhead = WAYPOINT_PATTERN_BASE_FOR_CALCULATION.substring(WAYPOINT_PATTERN_BASE_FOR_CALCULATION.indexOf(chars[0]) + 1)
    val waypointsUntilNext = waypointsAhead.substring(0, waypointsAhead.indexOf(chars[1]) + 1)
    return waypointsUntilNext.length
}

private fun calculateWaypointValue(ch: Char): Int = if (WAYPOINT_PATTERN.first() == ch) return WAYPOINT_PATTERN.length else WAYPOINT_PATTERN.indexOf(ch)
