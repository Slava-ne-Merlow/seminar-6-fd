package seminar.task11

fun firstAvailable(source: Sequence<String>, reserved: Set<String>): String? {
    return source.map{it.trim()}.filter {!it.isEmpty()}.firstOrNull{it !in reserved}
}
