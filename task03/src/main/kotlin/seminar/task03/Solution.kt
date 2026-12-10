package seminar.task03

data class Item(val name: String, val category: String?)
data class Order(val customer: String, val items: List<Item>)

fun allItems(orders: List<Order>): List<Item> {
    return orders.flatMap { it.items }
}

fun itemsByCategory(orders: List<Order>): Map<String, List<Item>> {
    val item = allItems(orders)
    return item.groupBy { it.category ?: "Без категории" }
}
