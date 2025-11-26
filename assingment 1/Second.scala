import scala.io.StdIn
object Second{
  def main(args: Array[String]): Unit = {
    val a = 10
    val b = 25
    val c = 15
    val d = 20
    var max = a
    if (b > max) max = b
    if (c > max) max = c
    if (d > max) max = d

    var secondMax = Int.MinValue
    if (a != max && a > secondMax) secondMax = a
    if (b != max && b > secondMax) secondMax = b
    if (c != max && c > secondMax) secondMax = c
    if (d != max && d > secondMax) secondMax = d

    println(s"Maximum number: $max")
    println(s"Second maximum number: $secondMax")
  }
}

