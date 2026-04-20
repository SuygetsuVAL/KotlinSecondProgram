
import kotlin.random.Random

fun printAll(strings: Collection<String>) { 
    for(s in strings) print("$s ") 
    println() 
} 
 
fun main(args: Array<String>) { 
    val stringList = listOf("one", "two", "one") 
    printAll(stringList) 
 
    val numbers = listOf("one", "two", "three", "four") 
    println("Number of elements: ${numbers.size}") 
    println("Third element: ${numbers.get(2)}") 
    println("Fourth element: ${numbers[3]}") 
    println("Index of element \"two\" ${numbers.indexOf("two")}") 
 
    //List elements (including nulls) can duplicate 
    val bob = Person("Bob", 31) 
    val people = listOf<Person>(Person("Adam", 20), bob, bob) 
    val people2 = listOf<Person>(Person("Adam", 20), Person("Bob", 31), bob) 
    println(people == people2) 
    bob.age = 32 
    println(people == people2) 

    // mutableListOf 
    val numbersM = mutableListOf(1, 2, 3, 4) 
    numbersM.add(5) 
    numbersM.removeAt(1) 
    numbersM[0] = 0 
    numbersM.shuffle() 
    println(numbersM) 
 
    val numbersStr = mutableListOf("one", "two", "three", "four") 
    numbersStr.add("five")   
    println(numbersStr) 

    // arrayListOf 
    val arrayList = arrayListOf(1, 2, 3) 
    print("ArrayList array : ") 
    for(item in arrayList){ 
        print("$item ") 
    } 
    print("\n") 
 
    arrayList += 9 
    print("Tambahkan elemen 9 dalam arrayList : ") 
    println(arrayList) 
 
    arrayList.reverse() 
    print("Reverse arrayList : ") 
    println(arrayList) 
 
    arrayList -= 1 
    print("Remove last element in arrayList : ") 
    println(arrayList) 
 
    arrayList += (1..5) 
    print("Add range in arrayList : ") 
    println(arrayList) 
} 
 
class Person(var name: String, var age: Int){}
