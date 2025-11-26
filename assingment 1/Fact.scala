import scala.io.StdIn
object Fact{
  def main(args: Array[String]): Unit = {
    var n=10
    var fact=1
    while(n>0){
      fact*=n
      n -=1
      }
      println(s"The factorial is: $fact")
    
  }
}

