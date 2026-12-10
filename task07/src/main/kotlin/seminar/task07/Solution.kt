package seminar.task07

fun badgeLabels(raw: List<String>): List<String> {
    return raw.mapNotNull { it.trim() }.filter { it.isNotEmpty() }.map {"Гость: "+it}
}
