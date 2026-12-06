package loops

/*
 * Project: Shapes (Shapes.kt)
 *
 * Creating a Square Pattern
 * 1. Review the square variables: sqSide (side length), sqChar1 and
 *    sqChar2 (3-character output for each column).
 * 2. Create an outer for loop from 1 to sqSide. Put a blank println()
 *    in the body to create each row.
 * 3. Add an inner for loop (before println()) over the same range, and
 *    print() sqChar1 for each column.
 *
 * Creating a Checker Board Pattern
 * 4. Replace the print() with an if expression: output sqChar1 when both
 *    loop variables are even OR both are odd, otherwise sqChar2.
 *
 * Creating a Triangle Pattern
 * 5. Review the triangle variables: triRows, triCount (inner while
 *    counter), triRowLen (row length), triChar1 and triChar2.
 * 6. Create an outer for loop counting down from triRows to 1, with a
 *    blank println() in the body.
 * 7. Add a while loop (before println()) that repeats while
 *    triCount < triRowLen, and increment triCount inside it.
 * 8. Print triChar1 in the while loop body.
 * 9. Reset triCount to 0 inside the for loop, outside the while loop,
 *    so every row prints.
 * 10. Decrement triRowLen at the end of the for loop body so the shape
 *     becomes a triangle instead of a square.
 *
 * Creating a Triangle Outline Pattern
 * 11. Copy the triangle code (steps 6-10) if you want to keep the full
 *     triangle, and set triRowLen back to triRows before the copy.
 * 12. Replace the print() with an if expression. A character is NOT an
 *     edge when all are true: triCount != 1, triCount != triRowLen, and
 *     the for variable != triRows. If so, output triChar2, otherwise
 *     triChar1.
 */

fun main() {
    // Square Variables
    val sqSide = 7
    val sqChar1 = "X  "
    val sqChar2 = "O  "
    // Write your code below
    for (i in 1..sqSide) {
        for (j in 1..sqSide) {
            if ((i + j) % 2 == 0) {
                print(sqChar1)
            } else {
                print(sqChar2)
            }
        }
        println()
    }

    println()

    // Triangle Variables
    val triRows = 10
    var triCount = 0
    var triRowLen = triRows
    val triChar1 = "/  "
    val triChar2 = "   "
    // Write your code below

    // Triangle 1: full triangle
    for (i in triRows downTo 1) {
        while (triCount < triRowLen) {
            triCount++
            print(triChar1)
        }
        triCount = 0
        triRowLen--
        println()
    }

    println()

    // Triangle 2: outline
    triRowLen = triRows
    for (i in triRows downTo 1) {
        while (triCount < triRowLen) {
            triCount++
            if (triCount != 1 && triCount != triRowLen && i != triRows) {
                print(triChar2)
            } else {
                print(triChar1)
            }
        }
        triCount = 0
        triRowLen--
        println()
    }
}