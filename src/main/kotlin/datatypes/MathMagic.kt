package datatypes

/*
 * Project: Magic Age Trick
 *
 * Variable Declarations
 * 1. Declare an immutable variable userName (String) with your name.
 * 2. Declare a mutable variable magicNum (Int), uninitialized for now.
 *
 * Abracadabra
 * 3. Multiply the first digit of your age by 5 and assign it to magicNum.
 * 4. Add 3 to magicNum.
 * 5. Multiply magicNum by 2 and reassign it.
 * 6. Add the second digit of your age and reassign it.
 * 7. Subtract 6 and reassign it, then print:
 *    "[name]'s age is [magicNum]."
 *
 * Goal: use arithmetic operators and variables to reveal your age.
 * Try different age digits and compare the outputs.
 */

fun main() {
    val userName = "Ayu"
    var magicNum: Int

    val firstDigit = 3
    val secondDigit = 0

    magicNum = firstDigit * 5
    magicNum += 3
    magicNum *= 2
    magicNum += secondDigit
    magicNum -= 6

    println("$userName's age is $magicNum.")
}