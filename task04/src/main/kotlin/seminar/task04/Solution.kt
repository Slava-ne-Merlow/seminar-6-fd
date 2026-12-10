package seminar.task04

data class CartLine(val name: String, val unitPrice: Int, val quantity: Int)
data class Receipt(val totalItems: Int, val totalCost: Long)

fun receipt(lines: List<CartLine>): Receipt = lines.fold(Receipt(0, 0L),
    { receipt, line -> Receipt((receipt.totalItems + line.quantity),
        (receipt.totalCost + line.quantity.toLong() * line.unitPrice
                ))})

