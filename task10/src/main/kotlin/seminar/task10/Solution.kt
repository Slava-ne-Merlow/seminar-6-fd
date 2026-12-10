package seminar.task10

data class Attendance(val current: Int, val peak: Int)

fun attendance(changes: List<Int>): Attendance {
    var peak = 0;
    return Attendance(changes.fold(0)
    { acc, at ->
        val n = acc + at;
        if (n > peak) peak = n;
        n
    }, peak)
}
