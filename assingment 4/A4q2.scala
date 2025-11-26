import scala.io.StdIn._

object A4q2{
  def main(args: Array[String]): Unit = {
    val arrayOfStrings = Array("rakesh", "dishant", "rohan", "harish", "rupesh", "pratik", "rahul")
    println("Enter a string to search for:")
    val searchString = readLine()
    val filteredStrings = arrayOfStrings.filter(_.contains(searchString))
    if (filteredStrings.isEmpty) {
      println(s"No elements contain the string $searchString")
    } else {
      println(s"Elements containing $searchString :")
      filteredStrings.foreach(println)
    }
  }
}

