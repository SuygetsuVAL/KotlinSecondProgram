
fun main(args: Array<String>) { 
    displayMessage("Rekayasa Perangkat Lunak", 10); 

    val listNumber = listOf(1,2,3,4,5,6) 
    println("Jumlah nilai pada elemen listNumber = ${getSum(listNumber)}") 

    var (x, y) = bigSmall(5,3) 
    println("Nilai x = $x") 
    println("Nilai y = $y") 

    println("Max value from max function = ${max(4,7)}") 
    println("Max value from newMax function = ${newMax(3,5)}") 

    connectToDb() 
    println() 
    connectToDb("sqlserver", "depandi") 
} 
 
fun displayMessage(msg: String, count: Int) { 
    var counter = 1 
    while(counter <= count ) { 
        println("$msg $counter") 
        counter++ 
    } 
} 
 
fun getSum(values: List<Int>) : Int { 
    var total = 0; 
    for (i in values) total += i 
    return total 
} 
 
fun bigSmall(a: Int, b:Int) : Pair<Int, Int> { 
    if(a > b) return Pair(a,b) 
    else { 
        return Pair(b,a) 
    } 
} 
 
fun max(a: Int, b:Int): Int { 
    val maxValue = if(a > b) a else b 
    return maxValue 
} 
 
fun newMax(a: Int, b:Int) : Int = if(a > b) a else b 
 
fun connectToDb(hostname: String = "localhost", 
                username: String = "mysql", 
                password:String = "secret") { 
    println("hostname : $hostname") 
    println("username : $username") 
    println("password : $password") 
}
