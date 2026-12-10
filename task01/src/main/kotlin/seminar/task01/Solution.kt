package seminar.task01

fun applyTwice(value: Int, operation: (Int) -> Int): Int = operation(value).let {operation(it)}

fun <T, R> transformList(values: List<T>, transform: (T) -> R): List<R> {
    val transformed: List<R> = values.map { transform(it) }
    return transformed
}

fun normalizeName(name: String): String {
    return name.trim().lowercase()
}

fun normalizeNames(names: List<String>): List<String> {
    return transformList(names, ::normalizeName)
}
