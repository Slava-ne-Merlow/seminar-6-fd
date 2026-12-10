package seminar.task02

data class Product(val name: String, val price: Int, val inStock: Boolean)

fun affordableNames(products: List<Product>, maxPrice: Int): List<String> {
    val result = products
        .filter { it.inStock }
        .filter { it.price <= maxPrice}
        .map { it.name }
    return result
}

fun validScores(raw: List<String>): List<Int> {
    val result = raw
        .mapNotNull { it.trim().toIntOrNull()}
        .filter { it in 0..100}
    return result
}
