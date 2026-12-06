package introtokotlin

/*
 * Project: ASCII Art
 *
 * Planning the Art
 * 1. Pick an image to recreate (e.g. robot, plant, cat).
 * 2. Draft the drawing first in a multiline comment, using letters,
 *    numbers, and symbols.
 *
 * Creating the Program
 * 3. Create the main() function.
 * 4. Inside main(), use one println() per line of the ASCII art.
 * 5. Run the program, check how the drawing looks, and edit until
 *    it looks right.
 *
 * Optional
 * 6. Add a background to the image.
 *    Recreate the art with a single print statement using \n.
 */

fun main() {
    val asciiCat = """
         /\_/\
        ( o.o )
         > ^ <
    """.trimIndent()

    println(asciiCat)
}