package seminar.task04

data class CartLine(val name: String, val unitPrice: Int, val quantity: Int)
data class Receipt(val totalItems: Int, val totalCost: Long)

fun receipt(lines: List<CartLine>): Receipt {
    val result = lines.fold(Receipt(0, 0)) {acc, line ->
        Receipt(
            totalItems = acc.totalItems + line.quantity,
            totalCost = acc.totalCost + line.unitPrice*line.quantity
        )
    }
    return result
}
