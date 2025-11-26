import scala.io.StdIn.readLine

object A3P4 {
  def main(args: Array[String]): Unit = {
    println("Enter a string to check if it's a palindrome:")
    val inputString = readLine()

    val normalizedString = inputString.replaceAll("\\s", "").toLowerCase

    if (isPalindrome(normalizedString)) {
      println("The string \"" + inputString + "\" is a palindrome.")
    } else {
      println("The string \"" + inputString + "\" is not a palindrome.")
    }
  }

  def isPalindrome(str: String): Boolean = {
    str == str.reverse
  }
}
