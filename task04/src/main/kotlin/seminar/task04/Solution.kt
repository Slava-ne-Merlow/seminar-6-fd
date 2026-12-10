package seminar.task04

data class CartLine(val name: String, val unitPrice: Int, val quantity: Int)
data class Receipt(val totalItems: Int, val totalCost: Long)

fun receipt(lines: List<CartLine>): Receipt {
    return lines.fold(Receipt(totalItems = 0, totalCost = 0L), { acc, value ->
        Receipt((acc.totalItems + value.quantity),
            (acc.totalCost + value.quantity.toLong() * value.unitPrice))
    })
}
