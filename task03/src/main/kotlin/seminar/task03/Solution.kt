package seminar.task03

data class Item(val name: String, val category: String?)
data class Order(val customer: String, val items: List<Item>)

fun allItems(orders: List<Order>): List<Item> = orders.flatMap(Order::items)

fun itemsByCategory(orders: List<Order>): Map<String, List<Item>> {
    return allItems(orders).groupBy { it.category ?: "Без категории"}
}
