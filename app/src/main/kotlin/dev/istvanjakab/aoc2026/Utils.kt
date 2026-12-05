package dev.istvanjakab.aoc2026

fun <T> checkResult(expected: T, actual: T) = check(expected == actual) { "Expected $expected but got $actual" }

fun readInputToList(source: String): List<Int> = getBufferedReader(source)
    ?.readLines()
    ?.map { it.toInt() }
    ?: error("Resource $source not found!")

fun readInputToString(source: String): String = getBufferedReader(source)
    ?.readAllAsString()
    ?: error("Resource $source not found!")

fun readInputToListOfLists(source: String): List<List<Char>> = getBufferedReader(source)
    ?.readLines()
    ?.map { it.toCharArray().toList() }
    ?: error("Resource $source not found!")


private fun getBufferedReader(source: String) = object {}.javaClass.getResourceAsStream("/$source")?.bufferedReader()