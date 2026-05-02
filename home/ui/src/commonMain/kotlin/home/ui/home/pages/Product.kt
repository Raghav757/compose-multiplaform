package home.ui.home.pages

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val originalPrice: Double? = null,
    val discountPercent: Int? = null,
    val imageUrl: String,
    val rating: Float,
    val reviewCount: Int,
   // val sizes: String = listOf("XS", "S", "M", "L", "XL").toString(),
    val category: String
)