package seminar.task01

fun applyTwice(value: Int, operation: (Int) -> Int): Int {
    val fir = operation(value)
    val sec = operation(fir)
    return sec
}

fun <T, R> transformList(values: List<T>, transform: (T) -> R): List<R> {
    val edited = mutableListOf<R>()
    for (i in values) {
        edited.add(transform(i))
    }
    return edited
}

fun normalizeName(name: String): String {
    return name.trim().lowercase()
}

fun normalizeNames(names: List<String>): List<String> {
    return transformList(names, ::normalizeName)
}
