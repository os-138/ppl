import scala.io.StdIn.readInt
import scala.io.StdIn.readLine

object A3P3 {
  def main(args: Array[String]): Unit = {
    
    val givenString = "Hello, World! This is a Scala program."

    println(s"Original String: $givenString")

    println("Enter the position of the character to remove (0-based index):")
    val position = readInt()

    if (position >= 0 && position < givenString.length) {
      
      val newString = removeCharacterAtPosition(givenString, position)

      println(s"New String after removing character at position $position: $newString")
    } else {
      println(s"Invalid position. It should be between 0 and ${givenString.length - 1}.")
    }
  }

  def removeCharacterAtPosition(str: String, position: Int): String = {
    str.take(position) + str.drop(position + 1)
  }
}
