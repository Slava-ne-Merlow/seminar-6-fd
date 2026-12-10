package seminar.task04

data class CartLine(val name: String, val unitPrice: Int, val quantity: Int)
data class Receipt(val totalItems: Int, val totalCost: Long)

fun receipt(lines: List<CartLine>): Receipt {
    return lines.fold(Receipt(0, 0L)) { s, i ->
        Receipt(
            totalItems = s.totalItems + i.quantity,
            totalCost = s.totalCost + i.quantity * i.unitPrice.toLong()
        )
    }
}
