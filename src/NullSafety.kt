
fun main(args: Array<String>){ 
    //Nullable types 
    var maybeNumber: Int? = 15 
    maybeNumber = null 
    println("maybeNumber: $maybeNumber ${maybeNumber?.hashCode()}") 

    // !! operator example
    println(maybeNumber!! * 2) 

    // Condition check
    if (maybeNumber != null) 
        println(maybeNumber * 2) 
    else 
        println("The entered value isn't a number") 

    // Safe call
    maybeNumber?.let { println(it) } 

    // Elvis
    var maybeWelcome: String? = "Hello world" 
    println(maybeWelcome?.length ?: 0) 
}
