package seminar.task01

fun applyTwice(value: Int, operation: (Int) -> Int): Int {
    val newValue  = operation(value)
    return operation(newValue)
}

fun <T, R> transformList(values: List<T>, transform: (T) -> R): List<R> {
    return values.map { transform(it) }
}

fun normalizeName(name: String): String {
    return name.trim().lowercase()
}

fun normalizeNames(names: List<String>): List<String> {
    return transformList(names, ::normalizeName)
}
