package seminar.task04

data class CartLine(val name: String, val unitPrice: Int, val quantity: Int)
data class Receipt(val totalItems: Int, val totalCost: Long)

fun receipt(lines: List<CartLine>): Receipt {
    val a = lines.fold(0) {acc, line -> acc + line.quantity}
    val b: Long = lines.fold(0L) {acc: Long, line -> acc + line.quantity.toLong() * line.unitPrice.toLong()}
    return Receipt(a, b)
}
