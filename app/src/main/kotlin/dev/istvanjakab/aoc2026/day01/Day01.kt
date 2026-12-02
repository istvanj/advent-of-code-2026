package dev.istvanjakab.aoc2026.day01

import dev.istvanjakab.aoc2026.checkResult
import dev.istvanjakab.aoc2026.readInputToList

private const val TOP_N = 3
private const val PART1_EXPECTED_EXAMPLE_RESULT = 186276
private const val PART2_EXPECTED_EXAMPLE_RESULT = 193050

/**
 * [Description](https://adventofcode.com/2026/day/1)
 */
fun main() {
    val exampleIdList = readInputToList("Day01-example.txt")
    checkResult(PART1_EXPECTED_EXAMPLE_RESULT, part1(exampleIdList))

    val idList = readInputToList("Day01.txt")
    println(part1(idList))

    checkResult(PART2_EXPECTED_EXAMPLE_RESULT, part2(exampleIdList))
    println(part2(idList))
}

private fun part1(idList: List<Int>): Int =
    multiplyTopNSortedWith(idList) { p0, p1 -> p1.second.compareTo(p0.second) }

private fun part2(idList: List<Int>): Int =
    multiplyTopNSortedWith(idList) { p0, p1 -> p0.second.compareTo(p1.second) }

private fun multiplyTopNSortedWith(idList: List<Int>, comparator: Comparator<in Pair<Int, Int>>): Int = idList.distinct()
    .associateWith { idList.count { item -> it == item } }
    .toList()
    .sortedWith(comparator)
    .take(TOP_N)
    .fold(1) { acc, pair -> acc * pair.first }