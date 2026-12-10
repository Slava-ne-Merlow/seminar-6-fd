import seminar.task01.applyTwice

fun validScores(raw: List<String>): List<Int> {
    val sc =  raw.map {it.trim()}.map{it.toIntOrNull()}.map {it?:-1}.filter {0<=it<=100};
    return sc;
}

fun main(){

}
