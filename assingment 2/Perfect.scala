import scala.util.Random 
object PerfectNumbers { 
  def isPerfect(n: Int): Boolean = { 
    var sum = 0 
    for (i <- 1 to (n/2) ) { 
      if (n % i == 0) 
          sum += i 
    } 
    sum == n 
  } 
 
  def main(args: Array[String]): Unit = { 
    println("Five random numbers:") 
    for (_ <- 1 to 5) { 
      val n = Random.nextInt(1000) + 1 
      println(s"$n is " + (if (isPerfect(n)) "Perfect" else "Not Perfect")) 
    } 
  } 
}
