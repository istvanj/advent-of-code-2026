package dev.istvanjakab.aoc2026.day04

import dev.istvanjakab.aoc2026.checkResult
import dev.istvanjakab.aoc2026.readInputToListOfLists

private const val PART1_EXPECTED_EXAMPLE_RESULT = 16
private const val PART2_EXPECTED_EXAMPLE_RESULT = 16

fun main() {
    checkResult(PART1_EXPECTED_EXAMPLE_RESULT, part1(readInputToListOfLists("Day04-example.txt")))
    val input = readInputToListOfLists("Day04.txt")
    println(part1(input))
    checkResult(PART2_EXPECTED_EXAMPLE_RESULT, part2(readInputToListOfLists("Day04-part2-example.txt")))
    println(part2(input))
}

private fun part1(barcodes: List<List<Char>>) = barcodes.sumOf { calculateInstructionLength(it) }

private fun part2(barcodes: List<List<Char>>) = calculateInstructionLength(barcodes.flatten())

private fun calculateInstructionLength(barcode: List<Char>): Int {
    val minLength = getMinLength(barcode)
    val maxLength = barcode.size
    if (minLength == maxLength) return maxLength

    lengthLoop@ for (length in minLength..maxLength) {
        val barcodeWindows = getWindowedBarcode(barcode, length)
        for (i in 0..<length) {
            val charAtIndex = barcodeWindows.firstOrNull { it[i].isNotQuestionMark() }?.get(i) ?: '?'
            if (
                charAtIndex.isQuestionMark() && barcodeWindows.any { it[i].isNotQuestionMark() } ||
                charAtIndex.isNotQuestionMark() && barcodeWindows.any { it[i] != charAtIndex && it[i].isNotQuestionMark() }
            ) {
                continue@lengthLoop
            }
        }
        return length
    }
    return 0
}

private fun getMinLength(barcode: List<Char>): Int {
    val distinctChars = barcode.filter { it.isNotQuestionMark() }.distinct()
    return if (distinctChars.isNotEmpty()) distinctChars.size else 1
}

private fun getWindowedBarcode(barcode: List<Char>, length: Int): List<List<Char>> {
    var barcodeWindows = barcode.windowed(length, length, true).toMutableList()
    if (barcodeWindows.any { it.size != length }) {
        val filledWindow = barcodeWindows.first { it.size != length }.fillToSizeWith(length)
        barcodeWindows = barcodeWindows.dropLast(1).toMutableList()
        barcodeWindows.add(filledWindow)
    }
    return barcodeWindows
}

private fun Char.isQuestionMark() = this == '?'

private fun Char.isNotQuestionMark() = !isQuestionMark()

private fun List<Char>.fillToSizeWith(size: Int, char: Char = '?'): List<Char> {
    assert(this.isNotEmpty())
    return List(size) { this.getOrElse(it) { char } }
}
