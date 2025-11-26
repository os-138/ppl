import scala.io.StdIn._

object A4q4 {
  def main(args: Array[String]): Unit = {
    println("Enter the first string:")
    val string1 = readLine()
    println("Enter the second string:")
    val string2 = readLine()
    val len1 = string1.length
    val len2 = string2.length
    val minLen = Math.min(len1, len2)
    val trimmedString1 = if (len1 > len2) string1.substring(len1 - minLen) else string1
    val trimmedString2 = if (len2 > len1) string2.substring(len2 - minLen) else string2

    val result = trimmedString1 + trimmedString2
    println(s"Resulting string: $result")
  }
}

