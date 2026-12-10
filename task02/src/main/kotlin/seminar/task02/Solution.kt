package seminar.task02

data class Product(val name: String, val price: Int, val inStock: Boolean)

fun affordableNames(products: List<Product>, maxPrice: Int): List<String> {
   val t =products.filter {it.price <= maxPrice&&it.inStock}
    return t.map{it.name}
}

fun validScores(raw: List<String>): List<Int> {
    val n:List<Int?> = raw.map{it.trim().toIntOrNull()}
    return n.filterNotNull().filter { it in 0..100}
}
