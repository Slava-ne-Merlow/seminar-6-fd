package seminar.task06

fun program(events: List<String>, accepts: (String) -> Boolean): List<String> {
    return events.filter {accepts(it)}
}
