object count {
  def main(args: Array[String]): Unit = {
    val inputString = "Hello, World! This Is A Scala Program."

    val uppercaseCount = inputString.count(_.isUpper)

    val lowercaseString = inputString.toLowerCase

    println(s"Original String: $inputString")
    println(s"Number of Uppercase Letters: $uppercaseCount")
    println(s"Lowercase String: $lowercaseString")
  }
}
