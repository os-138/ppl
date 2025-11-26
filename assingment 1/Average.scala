import scala.io.StdIn

object Average {
  def main(args: Array[String]): Unit = {
    println("Enter the first number (n1): ")
    val n1 = StdIn.readInt()

    println("Enter the second number (n2): ")
    val n2 = StdIn.readInt()

    var sum = 0
    var count = 0

    for (i <- n1 to n2) {
      sum += i
      count += 1
    }

    if (count > 0) {
      val average = sum.toDouble / count
      println(s"The average of numbers between $n1 and $n2 is: $average")
    } else {
      println("No numbers in the given range.")
    }
  }
}

