import scala.io.StdIn._

object A4q3{
  def main(args: Array[String]): Unit = 
  {
    println("Enter a string:")
    val inputString = readLine()
    val reversedWords = inputString.split("\\s+").map(_.reverse).mkString(" ")
    println(s"String with each word reversed: $reversedWords")
  }
}

