import scala.io.StdIn

object NumberConversion {
  def main(args: Array[String]): Unit = {

    def toBinary(n: Int): String = {
      if (n == 0) return "0"
      var num = n
      var binary = ""
      while (num > 0) {
        binary = (num % 2).toString + binary
        num = num / 2
      }
      binary
    }

    def toOctal(n: Int): String = {
      if (n == 0) return "0"
      var num = n
      var octal = ""
      while (num > 0) {
        octal = (num % 8).toString + octal
        num = num / 8
      }
      octal
    }

    print("Enter an integer: ")
    val num = StdIn.readInt()

    val binary = toBinary(num)
    val octal = toOctal(num)

    println(s"Binary representation of $num is: $binary")
    println(s"Octal representation of $num is: $octal")
  }
}
