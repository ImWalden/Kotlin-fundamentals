fun main(){
    ifInt()
    ifMultipleOr()
}
fun ifMultipleOr(){
    var pet = "dog"
    if (pet == "dog" || pet == "cat"){
        println("es un gato o un perro")
    }
}
fun ifMultiple(){
    var age = 20
    var parentPermission = false
    var imHappy = true

    if (age >= 20 && parentPermission && imHappy){
        println("puedo beber cervecita")
    }
}

fun ifInt(){
    var age = 20
    if(age > 18) {
        println("puedes beber cerveza")
    }else{
        println("cuidao que andas joven aún")
    }
}
fun ifBoolean(){
    var soyFeliz:Boolean = false
    if (!soyFeliz){
        println("quiero cuca")
    }
}
fun ifAnidado(){
    val animal = "pajaro"

    if (animal == "dog"){
        println("El diablo, es un perrito")
    }else if (animal == "gato"){
        println("Encontraste a un hpta gato")
    }else if (animal == "pajaro"){
        println("Efectivamente, es un pajaro")
    }else{
        println("sa monda que es")
    }
}
fun ifBasico(){
    val name = "juan"
    if(name == "juan"){
        println("epa la variable de name es juan")
    }else{
        println("Cuidao que ese no es juan")
    }
}