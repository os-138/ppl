object A4q1 {
  def main(args: Array[String]): Unit = {
    
    val string1 = "good morning"
    val string2 = "have a good day"
    
    
    if (string1.length == string2.length) {
      
      val concatenated = string1 + string1
      
    
      if (concatenated.contains(string2)) {
        println(s"$string2 is a rotation of  $string1")
      } else {
        println(s"$string2 is not a rotation of $string1")
      }
    } else {
      println(s"$string2 is not a rotation of $string1 because they have different lengths.")
    }
  }
}

