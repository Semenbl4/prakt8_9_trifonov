import kotlin.math.pow

data class student (
    var name:String="",
    var fam:String="",
    var otchest:String="",
    var pol:String="",
    var group:String="",
    var dr:String="",
    var rost:Double=0.0,
    var ves:Double=0.0,
    var vs:String=""
){ fun Getinfo(){
    var imt=String.format("%.1f",IMT(rost, ves))
    println("""
          Карточка студента
        ---------------------------
        ФИО:$name $fam $otchest
        Пол: $pol
        Группа:$group
        Дата рождения:$dr
        Рост/Вес: $rost см / $ves кг
        Вид спорта: $vs
        ИМТ:$imt
        ---------------------------
        """.trimIndent())
    }
}
fun IMT(rost: Double,ves: Double):Double {
    val rostvmetr=rost/100
    var mas= ves/rostvmetr.pow(2.0)
    return mas
}
