object SumOfPrimes { 
  def isPrime(n: Int): Boolean = { 
    if (n < 2) return false 
    for (i <- 2 to (n/2)) { 
      if (n % i == 0) return false 
    } 
    true 
  } 
 
  def main(args: Array[String]): Unit = { 
    var sum = 0 
    for (i <- 1 to 100) { 
      if (isPrime(i)) sum += i 
    } 
    println("Sum of primes between 1 and 100 = " + sum) 
  } 
} 
