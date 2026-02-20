
val age:Int = 20
var age2:Int = 30

val longExample:Long = 2038092839782983728

val floatExample:Float = 30.5f

val doubleExample:Double = 82392.98232

var exampleSuma = age + floatExample.toInt()

fun main() {
    showMyName("juan david medina")
    showMyAge(20)
    add(19, 20)
    val mySubtract = subtract(10, 5)
    println(mySubtract)
}
fun add(firstNumber: Int, secondNumber: Int){
    print("suma:")
    println(firstNumber + secondNumber)
}
fun subtract(firstNumber: Int, secondNumber: Int): Int{
    return firstNumber - secondNumber
}
fun showMyAge(currentAge:Int){
    println("Tengo $currentAge años")
}
fun showMyName(nombre:String){
    println("Me llamo $nombre")
}
fun variableAlfaNumerica(){

    val charExample:Char = 'a'

    val charExample1:Char = '@'

    val stringExample:String = "juan david medina"

    println("Hola que tal, me llamo $stringExample y tengo $age años")
}
fun variableBoolean(){

    //Variables Booleanas
    val exampleBoolean:Boolean = true
    val exampleBoolean2:Boolean = false
}
fun variablesNumericas(){

    // variables Numericas
    age2 = 32
    // Operaciones
    println("sumar: ")
    println( age + age2 )

    println("restar:")
    println( age - age2 )

    println("multiplicar:")
    println( age * age2 )

    println("dividir:")
    println( age / age2 )

    println(exampleSuma)

}