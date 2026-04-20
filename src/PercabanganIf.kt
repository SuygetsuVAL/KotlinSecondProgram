
import kotlin.io.*

fun main(args: Array<String>) { 
    //Conditions 
    if (15 > 5) 
        println("True") 
    println("The program continues here...") 

    //If - Else 
    val a:Int = 5 
    val b:Int = 2 
    var max: Int 
 
    if (a > b) { 
        max = a 
    } else { 
        max = b 
    } 
    println("Maximum of a or b is " + max) 
 
    //If - else if 
    var myVar: Int = 0 
    if (myVar == 0) { 
        myVar = 1 
    } else if(myVar == 1){ 
        myVar = 0 
    } else { 
        myVar = -1 
    } 
    println("Nilai myVar adalah " + myVar) 
 
    print("\nEnter a number : ") 
    val intNumber = readln().toInt() 
    if (intNumber > 5) 
        println("The number you entered is greater than 5!") 
    println("Thanks for the input!") 

    println("Enter a number between 10-20:")
    val number1 = readln().toInt() 
    if (number1 >= 10 && number1 <= 20) { 
        println("The condition has been met.") 
    } else { 
        println("You did it wrong.") 
    } 
 
    println("\nEnter a number between 10-20 or 30-40:")
    val number2 = readln().toInt() 
    if (((number2 >= 10) && (number2 <= 20)) || ((number2 >=30) && (number2 <= 40))) { 
        println("The condition has been met.") 
    } else { 
        println("You did it wrong.") 
    } 
}
