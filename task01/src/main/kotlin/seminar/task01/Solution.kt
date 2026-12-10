package seminar.task01

fun applyTwice(value: Int, operation: (Int) -> Int): Int {
    val res1 = operation(value)
    val res2 = operation(res1)
    return res2
}

fun <T, R> transformList(values: List<T>, transform: (T) -> R): List<R> {
    if (values.isEmpty()) return emptyList()
    return values.map {transform(it)}
}

fun normalizeName(name: String): String {
    return name.trim().lowercase()
}

fun normalizeNames(names: List<String>): List<String> {
    return transformList(names, ::normalizeName)
}
