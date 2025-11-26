import scala.io.StdIn
object Number1 {
  def main(args: Array[String]): Unit = {
    val number = 10

    if (number > 0) {
      println(s"$number is positive.")
    } else if (number < 0) {
      println(s"$number is negative.")
    } else {
      println(s"$number is zero.")
    }
  }
}
