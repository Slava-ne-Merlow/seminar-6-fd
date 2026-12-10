package seminar.task02

data class Product(val name: String, val price: Int, val inStock: Boolean)

fun affordableNames(products: List<Product>, maxPrice: Int): List<String> {
    val list = mutableListOf<String>()
    products.filter { it.inStock }
        .filter { it.price <= maxPrice }.forEach { list.add(it.name) }
    return list
}

fun validScores(raw: List<String>): List<Int> {
    return raw.map { it.trim().toIntOrNull() }.filterNotNull().filter { it in 0..100 }
}
