package dev.istvanjakab.aoc2026.day04

import dev.istvanjakab.aoc2026.checkResult
import dev.istvanjakab.aoc2026.readInputToListOfLists

private const val PART1_EXPECTED_EXAMPLE_RESULT = 16
private const val PART2_EXPECTED_EXAMPLE_RESULT = 16

private val BARCODE_CHARS = listOf('r', 'o', 'y', 'g', 'b', 'v')

fun main() {
    checkResult(PART1_EXPECTED_EXAMPLE_RESULT, part1(readInputToListOfLists("Day04-example.txt")))
    println(part1(readInputToListOfLists("Day04.txt")))

//    checkResult(PART2_EXPECTED_EXAMPLE_RESULT, part2(readInputToListOfLists("Day04-part2-example.txt")))
//    println(part2(readInputToListOfLists("Day04.txt")))
}

private fun part1(barcodes: List<List<Char>>) = barcodes.sumOf { calculateInstructionLength(it) }

private fun part2(barcodes: List<List<Char>>) = calculateInstructionLength(barcodes.flatten())

private fun calculateInstructionLength(barcode: List<Char>): Int {
    val minLength = getMinLength(barcode)
    val maxLength = barcode.size

    if (minLength == maxLength) return maxLength

    for (i in minLength..maxLength) {
        if (rec(0, mutableListOf(), i, barcode)) {
            return i
        }
    }
    return 0
}

private fun rec(depth: Int, instruction: MutableList<Char>, instructionSize: Int, barcode: List<Char>): Boolean {
    if (depth == instructionSize) {
        return instruction.repeatToSize(barcode.size).equalsBarcode(barcode)
    } else {
        for (i in BARCODE_CHARS.indices) {
            instruction.addLast(BARCODE_CHARS[i])
            val recRes = rec(depth + 1, instruction, instructionSize, barcode)
            if (recRes) return true else instruction.removeLast()
        }
        return false
    }
}

fun List<Char>.equalsBarcode(barcode: List<Char>): Boolean {
    val indices = barcode.indices.filter { barcode[it].isQuestionMark() }.toList()
    return barcode.filterIndexed { index, _ -> indices.none { index == it } } == this.filterIndexed { index, _ -> indices.none { index == it } }
}

private fun getMinLength(barcode: List<Char>): Int {
    val differentChars = mutableListOf<Char>()
    barcode.forEach {
        if (it != '?' && !differentChars.contains(it)) differentChars.add(it)
    }
    if (differentChars.isEmpty()) return 1
    return differentChars.size
}

private fun Char.isQuestionMark() = this == '?'

private fun Char.isNotQuestionMark() = !isQuestionMark()

private fun <T> List<T>.repeatToSize(size: Int): List<T> {
    assert(this.isNotEmpty())
    return List(size) { this[it % this.size] }
}
