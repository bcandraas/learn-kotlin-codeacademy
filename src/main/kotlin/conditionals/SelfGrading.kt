package conditionals

/*
 * Project: Quiz Grader (Quiz.kt)
 *
 * Creating Quiz Questions
 * 1. Ask "What is 75 / 5?" and store the input as an Int in studentAnswer1.
 * 2. Ask for y in "6 * 2y = 36" and store it as an Int in studentAnswer2.
 * 3. Ask for the triangle type with two equal sides and store it
 *    as a String in studentAnswer3.
 * 4. Ask for the value of 8 * 6 - (3 - 2) and store it as an Int
 *    in studentAnswer4.
 *
 * Grading the Quiz
 * 5. Create points = 0 to track the score.
 * 6. Q1: correct answer gives +25 points.
 * 7. Q2: correct gives +25. Off by 1 (plus or minus) gives +20 and prints
 *    "The answer [studentAnswer2] is within 1 point of [quizAnswer2]."
 *    Otherwise +1.
 * 8. Q3: correct gives +25. "equilateral" gives +10. Otherwise +1.
 * 9. Q4: correct gives +25. Between 44 and 54 gives +20. Otherwise +1.
 *
 * Returning a Final Grade
 * 10. Print the letter grade based on points:
 *     0-59 F, 60-69 D, 70-79 C, 80-89 B, 90-100 A, 101-110 A+.
 * 11. Run the program in the terminal to test it.
 *
 * Optional
 * 12. Write your own quiz questions, and rewrite the grading
 *     using when instead of if/else-if/else (or vice versa).
 */

fun main() {
    val quizAnswer1 = 15
    val quizAnswer2 = 3
    val quizAnswer3 = "isosceles"
    val quizAnswer4 = 47

    // Write your code below
    println("What is 75 / 5?")
    val studentAnswer1 = readln().toIntOrNull() ?: 0

    println("What is the value of y in 6 * 2y = 36?")
    val studentAnswer2 = readln().toIntOrNull() ?: 0

    println("What is the name of the type of triangle that has two equal sides?")
    val studentAnswer3 = readln().trim().lowercase()

    println("What is the value of 8 * 6 - (3 - 2)?")
    val studentAnswer4 = readln().toIntOrNull() ?: 0

    var points = 0

    if (studentAnswer1 == quizAnswer1) {
        points += 25
    }

    if (studentAnswer2 == quizAnswer2) {
        points += 25
    } else if (studentAnswer2 == quizAnswer2 + 1 || studentAnswer2 == quizAnswer2 - 1) {
        println("The answer $studentAnswer2 is within 1 point of $quizAnswer2.")
        points += 20
    } else {
        points++
    }

    if (studentAnswer3 == quizAnswer3) {
        points += 25
    } else if (studentAnswer3 == "equilateral") {
        points += 10
    } else {
        points++
    }

    if (studentAnswer4 == quizAnswer4) {
        points += 25
    } else if (studentAnswer4 in 44..54) {
        points += 20
    } else {
        points++
    }

    when (points) {
        in 0..59 -> println("$points points is an F.")
        in 60..69 -> println("$points points is a D.")
        in 70..79 -> println("$points points is a C.")
        in 80..89 -> println("$points points is a B.")
        in 90..100 -> println("$points points is an A.")
        in 101..110 -> println("$points points is an A+.")
        else -> println("Not a valid value.")
    }
}