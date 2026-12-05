package dev.istvanjakab.aoc2026.day03

import dev.istvanjakab.aoc2026.checkResult
import dev.istvanjakab.aoc2026.readInputToListOfLists
import kotlin.math.min

private const val PART1_EXPECTED_EXAMPLE_RESULT = 2
private const val PART2_EXPECTED_EXAMPLE_RESULT = 5
private const val TREE_CHAR = '#'

fun main() {
    val exampleMap = readInputToListOfLists("Day03-example.txt")
    checkResult(PART1_EXPECTED_EXAMPLE_RESULT, part1(exampleMap))

    val map = readInputToListOfLists("Day03.txt")
    println(part1(map))

    val exampleMapPart2 = readInputToListOfLists("Day03-part2-example.txt")
    checkResult(PART2_EXPECTED_EXAMPLE_RESULT, part2(exampleMapPart2))
    println(part2(map))

}

private fun part1(map: List<List<Char>>): Int {
    return findSquareCount(map, getSideLengthToCheck(map))
}

private fun part2(map: List<List<Char>>): Int {
    return findSquareCount(map, getSideLengthToCheck(map), true)
}

private fun getSideLengthToCheck(map: List<List<Char>>): Int = min(map.size, map.maxBy { it.size }.size)

private fun findSquareCount(map: List<List<Char>>, sideLength: Int, enableRotation: Boolean = false): Int {
    val foundSquares = mutableListOf<Square>()

    for (i in 0 until sideLength) {
        val row = map[i]
        for (j in 0 until row.lastIndex) {
            isTreeWithPatternNeighbour(map, foundSquares, Coordinates(i, j), sideLength, enableRotation)
        }
    }
    return foundSquares.size
}

private fun isTreeWithPatternNeighbour(
    map: List<List<Char>>, foundSquares: MutableList<Square>, checkCoords: Coordinates, sideLength: Int, enableRotation: Boolean
) {
    for (i in 0 until sideLength) {
        for (j in 0 until sideLength) {
            isTreeWithPatternNeighbour(map, foundSquares, Vector(i, j), Vector(i, j), mutableListOf(), checkCoords, sideLength, enableRotation)
        }
    }
}


private fun isTreeWithPatternNeighbour(
    map: List<List<Char>>,
    foundSquares: MutableList<Square>,
    initialVector: Vector,
    vector: Vector,
    foundNeighbours: MutableList<Coordinates>,
    checkCoords: Coordinates,
    sideLength: Int,
    enableRotation: Boolean
) {
    if (noDistance(initialVector.a, initialVector.b)) return
    if (wouldSearchForRotatedSquares(enableRotation, initialVector.a, initialVector.b)) return

    if (map[checkCoords.x][checkCoords.y].isTree()) {
        if (isAlreadyPartOfFoundSquare(foundSquares, initialVector, checkCoords, foundNeighbours)) return
        if (isLastCornerOfSquare(foundNeighbours)) {
            foundSquares.add(Square(initialVector, foundNeighbours + checkCoords))
            return
        } else {
            foundNeighbours += checkCoords
            val nextStep = getNextCoordinatesToCheck(checkCoords, vector, sideLength) ?: return
            val (nextCoordinates, nextVector) = nextStep
            return isTreeWithPatternNeighbour(map, foundSquares, initialVector, nextVector, foundNeighbours, nextCoordinates, sideLength, enableRotation)
        }
    }
}

private fun noDistance(a: Int, b: Int) = a == 0 && b == 0

private fun wouldSearchForRotatedSquares(rotationEnabled: Boolean, a: Int, b: Int) = !rotationEnabled && a != 0 && b != 0

private fun isLastCornerOfSquare(foundNeighbours: List<Coordinates>) = foundNeighbours.size == 3

private fun isAlreadyPartOfFoundSquare(
    foundSquares: MutableList<Square>,
    initialVector: Vector,
    checkCoords: Coordinates,
    foundNeighbours: MutableList<Coordinates>
): Boolean =
    (foundNeighbours.size >= 2)
        .and(
            foundSquares.find {
                it.initialVector == initialVector && it.coordinatesList.contains(checkCoords) && it.coordinatesList.containsAll(foundNeighbours)
            } != null
        )

private fun getNextCoordinatesToCheck(currentCoordinates: Coordinates, vector: Vector, sideLength: Int): Pair<Coordinates, Vector>? {
    val rotatedVector = vector.rotateBy90Degrees()
    val newCoordinates = currentCoordinates.rotateWithVector(rotatedVector)
    return if (newCoordinates.x !in 0..<sideLength || newCoordinates.y !in 0..<sideLength) {
        null
    } else {
        newCoordinates to rotatedVector
    }
}

private fun Char.isTree() = this == TREE_CHAR

data class Coordinates(val x: Int, val y: Int) {
    override fun toString(): String {
        return "($x,$y)"
    }

    fun rotateWithVector(vector: Vector): Coordinates {
        return Coordinates(this.x + vector.a, this.y + vector.b)
    }

}

data class Vector(val a: Int, val b: Int) {

    fun rotateBy90Degrees() = Vector(-this.b, this.a)

    override fun toString(): String {
        return "($a,$b)"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as Vector

        return if (this.a == 0 || this.b == 0) {
            (this.a == other.a && this.b == other.b) ||
                    (this.b == other.a && this.a == other.b)
        } else {
            this.a == other.a && this.b == other.b
        }
    }
}

data class Square(val initialVector: Vector, val coordinatesList: List<Coordinates>)
