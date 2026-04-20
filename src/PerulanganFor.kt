
fun main(args: Array<String>) { 
    //The for loop 
    for (i in 1..10) { 
        print("$i ") 
    } 
    print('\n') 
 
    print('\n') 
    val arrInt = arrayOf(1, 2, 3, 4) 
    for (i in arrInt) println("values of the array " +i) 
 
    print('\n') 
    val listInt = listOf(1, 22, 83, 4) 
    for ((index, value) in listInt.withIndex()) { 
        println("the element at $index is $value") 
    } 

    println("Simple multiplication table using loops:")
    for (i in 1..10) { 
        print("$i ") 
    } 
    println() 
    for (i in 1..10) { 
        print("${i * 2} ") 
    } 
    println() 
    for (i in 1..10) { 
        print("${i * 3} ") 
    } 
    println() 
    for (i in 1..10) { 
        print("${i * 4} ") 
    } 
    println() 
    for (i in 1..10) { 
        print("${i * 5} ") 
    } 
    println() 
    for (i in 1..10) { 
        print("${i * 6} ") 
    } 
    println() 
    for (i in 1..10) { 
        print("${i * 7} ") 
    } 
    println() 
    for (i in 1..10) { 
        print("${i * 8} ") 
    } 
    println() 
    for (i in 1..10) { 
        print("${i * 9} ") 
    } 
    println() 
    for (i in 1..10) { 
        print("${i * 10} ") 
    } 
 
    println("\n\nHere's a simple multiplication table using nested loops:") 
    for (i in 1..10) { 
        for (j in 1..10) { 
            print("${i * j} ") 
        } 
        println() 
    } 

    println("Exponent calculator") 
    println("===================") 
    println("Enter the base: ") 
    val base = readln().toInt() 
    println("Enter the exponent: ") 
    val exp = readln().toInt() 
    var result = base 
    for (i in 1..exp-1) { 
        result = result * base 
    } 
    println("Result: $result") 
    println("Thank you for using our exponent calculator") 
}
