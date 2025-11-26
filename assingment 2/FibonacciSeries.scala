object FibonacciSeries {
  def fibonacciUpTo(n: Int): Unit = {
    var a = 0
    var b = 1

    print(s"Fibonacci series up to $n: ")

    while (a <= n) {
      print(s"$a ")
      val next = a + b
      a = b
      b = next
    }
    println()
  }

  def main(args: Array[String]): Unit = {
    println("Enter the upper limit number:")
    val limit = scala.io.StdIn.readInt()
    fibonacciUpTo(limit)
  }
}

