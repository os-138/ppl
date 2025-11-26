import scala.io.StdIn.readLine

object occurence {
  def main(args: Array[String]): Unit = {
    val givenString = "Hello, World! This is a Scala program."

    println("Enter a character to count its occurrences in the given string:")
    val inputChar = readLine().charAt(0)

      val occurrences = givenString.count(_.toLower == inputChar.toLower)
      println(s"Given String: $givenString")
      println(s"Character '$inputChar' occurs $occurrences times in the string.")
    
    
  }
}
