import java.lang.NumberFormatException

fun main() = try{
var students=Array(5) {i->student()}
println("Сколько студентов хотите ввести")
var count= readln().toInt()
var i=0
for(i in i ..count){
    println("Студент ${i+1}")
    println("Введите фамилию")
    students[i].fam= readln()
    println("Введите имя")
    students[i].name= readln()
    println("Введите отчество")
    students[i].otchest= readln()
    println("Введите пол")
    students[i].pol= readln()
    println("Введите группу")
    students[i].group= readln()
    println("Введите дату рождения")
    students[i].dr= readln()
    println("Введите рост")
    students[i].rost= readln().toDouble()
    if(students[i].rost<100 || students[i].rost>250){
        println("такого роста быть не может")

    }
    println("Введите вес")
    students[i].ves= readln().toDouble()
    if(students[i].ves<20 || students[i].ves>250){
        println("такого веса быть не может")

    }
    println("Введите вид спорта")
    students[i].vs= readln()



}
for(i in i..count){
    students[i].Getinfo()
}

}catch (e:NumberFormatException){
    println("Неверный формат данных")
}

private operator fun Boolean.iterator() {

}
