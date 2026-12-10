package seminar.task09

data class Attempt(val name: String, val solved: Boolean)

fun repeatSolvers(attempts: List<Attempt>): Map<String, Int> {
    return attempts.filter {it.solved}.groupingBy { it.name }.eachCount().filter{it.value >=2};
}
