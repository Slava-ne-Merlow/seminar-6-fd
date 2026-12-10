package seminar.task08

data class Day(val stops: List<String>)

fun visitedStops(days: List<Day>, closed: Set<String>): List<String> {
    return days.flatMap { it.stops}.filter {!(closed.contains(it)) }
}
