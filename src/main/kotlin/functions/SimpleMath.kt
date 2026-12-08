package functions

// Write your code below
fun getListOfNumbers(): List<Int> {
    val myList = mutableListOf<Int>()
    println("Enter 7 numbers:")
    for (i in 1..7) {
        val inputNumber = readln().toIntOrNull() ?: 0
        myList.add(inputNumber)
    }
    return myList
}

fun findMax(numbers: List<Int>): Int {
    var largestNumber = numbers[0]
    for (number in numbers) {
        if (number > largestNumber) {
            largestNumber = number
        }
    }
    return largestNumber
}

fun findMin(numbers: List<Int>): Int {
    var smallestNumber = numbers[0]
    for (number in numbers) {
        if (number < smallestNumber) {
            smallestNumber = number
        }
    }
    return smallestNumber
}

fun findAverage(numbers: List<Int>): Double{
    var sum = 0
    for (number in numbers) {
        sum += number
    }
    return sum.toDouble() / numbers.size
}

fun checkIfListContains(numbers: List<Int>, checkNum: Int): Boolean {
    for (number in numbers) {
        if (number == checkNum) {
            return true
        }
    }
    return false
}

fun main() {
    // Write more code below
    val values = getListOfNumbers()

    val largestValue = findMax(values)
    println("The largest number is $largestValue")

    val smallestValue = findMin(values)
    println("The smallest number is $smallestValue")

    val average = findAverage(values)
    println("The average is $average")

    println("Enter number to check: ")
    val numToFind = readln().toIntOrNull() ?: 0

    val containsValue = checkIfListContains(values, numToFind)
    if (containsValue) {
        println("Number $numToFind is in the list")
    } else {
        println("Number $numToFind is not in the list")
    }
}