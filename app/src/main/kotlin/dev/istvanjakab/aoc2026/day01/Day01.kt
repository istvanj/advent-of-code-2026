package dev.istvanjakab.aoc2026.day01

import dev.istvanjakab.aoc2026.checkResult
import dev.istvanjakab.aoc2026.readInputToList

const val TOP_N = 3
const val EXPECTED_EXAMPLE_RESULT = 186276

/**
 * [Description](https://adventofcode.com/2026/day/1)
 */
fun main() {
    val exampleIdList = readInputToList("Day01-example.txt")
    checkResult(EXPECTED_EXAMPLE_RESULT, part1(exampleIdList))

    val part1Input = readInputToList("Day01.txt")
    println(part1(part1Input))
}

fun part1(idList: List<Int>): Int = idList.distinct()
    .associateWith { idList.count { item -> it == item } }
    .toList()
    .sortedByDescending { it.second }
    .take(TOP_N)
    .fold(1) { acc, pair -> acc * pair.first }