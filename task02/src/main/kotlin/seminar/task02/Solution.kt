package seminar.task02

data class Product(val name: String, val price: Int, val inStock: Boolean)

fun affordableNames(products: List<Product>, maxPrice: Int): List<String> {
    return products.filter {it.inStock}.filter {it.price <= maxPrice}.map { it.name };
}

fun validScores(raw: List<String>): List<Int> {
    val sc =  raw.map {it.trim()}.map{it.toIntOrNull()}.map {it?:-1}.filter {it >= 0 && it <= 100};
    return sc;
}
