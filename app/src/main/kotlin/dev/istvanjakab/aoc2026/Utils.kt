package dev.istvanjakab.aoc2026

fun <T> checkResult(expected: T, actual: T) = check(expected == actual) { "Expected $expected but got $actual" }

fun readInputToList(source: String): List<Int> = object {}.javaClass.getResourceAsStream("/$source")?.bufferedReader()
    ?.readLines()
    ?.map { it.toInt() }
    ?: error("Resource $source not found!")