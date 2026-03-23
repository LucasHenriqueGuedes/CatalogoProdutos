package com.example.catalogoprodutos

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val imageUrl: String,
    val category: Category,
    val badge: Badge? = null
)

enum class Category(val label: String) {
    ELECTRONICS("Eletrônicos"),
    CLOTHES("Roupas"),
    BOOKS("Livros"),
    SPORTS("Esportes"),
    HOME("Casa")
}

enum class Badge(val label: String) {
    NEW("Novo"),
    HOT("Top"),
    PROMO("Promo")
}