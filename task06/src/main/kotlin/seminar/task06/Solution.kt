package seminar.task06

import sun.nio.ch.Net.accept

fun program(events: List<String>, accepts: (String) -> Boolean): List<String> {
    return events.filter { accepts(it) }
}
