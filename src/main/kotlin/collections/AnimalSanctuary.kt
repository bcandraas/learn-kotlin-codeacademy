package collections

/*
 * Project: Chimp Caretaker Shift Tracker
 *
 * Preparing for the Day
 * 1. Create an immutable list, responsibilities: "feed the chimps",
 *    "play a random game", "conduct a health check on Foxie".
 * 2. Create counters responsibilitiesComplete = 0 and timeSpent = 0,
 *    plus totalShiftTime = 4 (constant).
 * 3. Create two maps:
 *    - foxiesHealthCheck: empty mutable map (String keys, Any? values)
 *    - chimpsHaveEaten: mutable map of Bonnie, Jubilee, Frodo, Foxie,
 *      all set to false.
 *
 * Feeding the Chimps
 * 4. Print "First, [first responsibility]."
 * 5. For each chimp, print "Feeding [name]...." and set their value to true.
 * 6. Add 1 to timeSpent and responsibilitiesComplete, then print
 *    "All chimps have now been fed! You've completed [done] / [total]
 *    responsibilities." (total = responsibilities.size)
 *
 * Playing a Random Game
 * 7. Print "Next, [second responsibility]."
 * 8. Create a set, games ("tug-of-war with a blanket", "catch and throw",
 *    "number game"), pick randomGame with random(), and print it.
 * 9. Add 1 to both counters, then print "Each chimp has now played a game
 *    of [randomGame]! You've completed [done] / [total] responsibilities."
 *
 * Conducting a Health Check
 * 10. Print "Next, [third responsibility]."
 * 11. Add "temperature" = 32.7 and "mood" = "happy" to foxiesHealthCheck,
 *     then print "Foxie has a temperature of [temperature] and is
 *     feeling [mood]."
 * 12. Add 1 to both counters, then print "You've now completed
 *     [done] / [total] responsibilities."
 *
 * Wrapping Up
 * 13. Use if / else-if / else:
 *     - all done and timeSpent <= totalShiftTime: congratulate on time
 *     - all done and timeSpent >= totalShiftTime: complete but overtime
 *     - otherwise: not complete and took extra time
 * 14. Run several times, use escape sequences (\n) to format output,
 *     and test different timeSpent values.
 *
 * Optional Challenges
 * 15. - Notify the vet if a chimp's temperature is above 32.7 C.
 *     - Avoid repeating responsibilities.size.
 *     - Add an extra responsibility and adjust the project.
 */

fun main() {
    // Setup
    val responsibilities = listOf(
        "feed the chimps",
        "play a random game",
        "conduct a health check on Foxie",
        "clean the chimp enclosure"  // new responsibility
    )
    val totalResponsibilities = responsibilities.size  // computed once, reused everywhere

    var responsibilitiesComplete = 0
    var timeSpent = 0
    val totalShiftTime = 4
    val maxNormalTemperature = 32.7

    val foxiesHealthCheck = mutableMapOf<String, Any?>()
    val chimpsHaveEaten = mutableMapOf("Bonnie" to false, "Jubilee" to false, "Frodo" to false, "Foxie" to false)

    // Each responsibility takes one hour, so this updates the counters and prints progress
    fun completeResponsibility(message: String) {
        timeSpent += 1
        responsibilitiesComplete += 1
        println("$message You've completed $responsibilitiesComplete / $totalResponsibilities responsibilities.")
    }

    // 1. Feeding the chimps
    println("First, ${responsibilities[0]}.")

    for (chimp in chimpsHaveEaten.keys) {
        println("Feeding $chimp....")
        chimpsHaveEaten[chimp] = true
    }

    completeResponsibility("All chimps have now been fed!")

    // 2. Playing a random game
    println("Next, ${responsibilities[1]}.")

    val games = setOf("tug-of-war with a blanket", "catch and throw", "number game")
    val randomGame = games.random()
    println(randomGame)

    completeResponsibility("Each chimp has now played a game of $randomGame!")

    // 3. Health check
    println("Next, ${responsibilities[2]}.")

    foxiesHealthCheck["temperature"] = 32.7
    foxiesHealthCheck["mood"] = "happy"
    println("Foxie has a temperature of ${foxiesHealthCheck["temperature"]} and is feeling ${foxiesHealthCheck["mood"]}.")

    completeResponsibility("Health check done!")

    // Vet notification (challenge 1)
    val temperature = foxiesHealthCheck["temperature"] as? Double
    if (temperature != null && temperature > maxNormalTemperature) {
        println("Temperature is higher than $maxNormalTemperature degrees Celsius. Please notify the vet!")
    }

    // 4. Cleaning the enclosure (challenge 3)
    println("Next, ${responsibilities[3]}.")
    println("Cleaning the enclosure....")

    completeResponsibility("The enclosure is clean!")

    // Wrapping up
    val allComplete = responsibilitiesComplete == totalResponsibilities

    if (timeSpent <= totalShiftTime && allComplete) {
        println("Congratulations on completing all the responsibilities on time!")
    } else if (timeSpent >= totalShiftTime && allComplete) {
        println("All responsibilities were complete, but with overtime.")
    } else {
        println("Not all responsibilities were complete, and it took extra time.")
    }
}