package seminar.task04

data class CartLine(val name: String, val unitPrice: Int, val quantity: Int)
data class Receipt(val totalItems: Int, val totalCost: Long)

fun receipt(lines: List<CartLine>): Receipt {
    return Receipt(lines.fold (0, { acc, a -> acc + a.quantity }), lines.fold (0L, { acc, a ->
        acc + a.quantity.toLong()*a.unitPrice.toLong()
    })
    )
}
