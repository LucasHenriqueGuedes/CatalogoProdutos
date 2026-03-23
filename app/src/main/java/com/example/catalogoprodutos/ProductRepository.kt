package com.example.catalogoprodutos

object ProductRepository {

    fun getByCategory(category: Category): List<Product> =
        allProducts.filter { it.category == category }

    private val allProducts = listOf(

        // ── Eletrônicos ──────────────────────────────────────────────
        Product(1,  "Smartphone Pro X",   "128 GB · câmera 108 MP",            2499.0,
            "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=400&q=80",
            Category.ELECTRONICS, Badge.HOT),
        Product(2,  "Fone Bluetooth",     "Cancelamento de ruído ativo",         349.0,
            "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400&q=80",
            Category.ELECTRONICS, Badge.NEW),
        Product(3,  "Smartwatch S3",      "Monitor cardíaco · GPS",              899.0,
            "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=400&q=80",
            Category.ELECTRONICS),
        Product(4,  "Tablet 10\"",        "4 GB RAM · 64 GB armazenamento",    1199.0,
            "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=400&q=80",
            Category.ELECTRONICS, Badge.PROMO),
        Product(5,  "Notebook Ultra",     "Ryzen 7 · 16 GB RAM · SSD 512 GB", 4299.0,
            "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=400&q=80",
            Category.ELECTRONICS, Badge.HOT),
        Product(6,  "Câmera DSLR",        "24 MP · lente 18-55 mm",            2899.0,
            "https://images.unsplash.com/photo-1516035069371-29a1b244cc32?w=400&q=80",
            Category.ELECTRONICS),

        // ── Roupas ───────────────────────────────────────────────────
        Product(7,  "Jaqueta Jeans",      "Corte slim · 100% algodão",           189.0,
            "https://images.unsplash.com/photo-1551537482-f2075a1d41f2?w=400&q=80",
            Category.CLOTHES, Badge.NEW),
        Product(8,  "Tênis Running",      "Amortecimento extra · leve",          299.0,
            "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400&q=80",
            Category.CLOTHES, Badge.HOT),
        Product(9,  "Camiseta Premium",   "Dry-fit · respirável",                 79.0,
            "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=400&q=80",
            Category.CLOTHES),
        Product(10, "Calça Jogger",       "Conforto e estilo urbano",            149.0,
            "https://images.unsplash.com/photo-1594938298603-c8148c4dae35?w=400&q=80",
            Category.CLOTHES, Badge.PROMO),

        // ── Livros ───────────────────────────────────────────────────
        Product(11, "Clean Code",         "Robert C. Martin",                     89.0,
            "https://images.unsplash.com/photo-1532012197267-da84d127e765?w=400&q=80",
            Category.BOOKS, Badge.HOT),
        Product(12, "O Poder do Hábito",  "Charles Duhigg",                       49.0,
            "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?w=400&q=80",
            Category.BOOKS),
        Product(13, "Deep Work",          "Cal Newport",                           59.0,
            "https://images.unsplash.com/photo-1512820790803-83ca734da794?w=400&q=80",
            Category.BOOKS, Badge.NEW),
        Product(14, "Sapiens",            "Yuval Noah Harari",                     69.0,
            "https://images.unsplash.com/photo-1589829085413-56de8ae18c73?w=400&q=80",
            Category.BOOKS, Badge.PROMO),

        // ── Esportes ─────────────────────────────────────────────────
        Product(15, "Bicicleta MTB",      "21 marchas · aro 29",               1899.0,
            "https://images.unsplash.com/photo-1485965120184-e220f721d03e?w=400&q=80",
            Category.SPORTS, Badge.HOT),
        Product(16, "Raquete de Tênis",   "Grafite · 300 g · adulto",            249.0,
            "https://images.unsplash.com/photo-1617083934551-ac1f4f43b0e3?w=400&q=80",
            Category.SPORTS),
        Product(17, "Luva de Boxe",       "Couro legítimo · 12 oz",              189.0,
            "https://images.unsplash.com/photo-1549719386-74dfcbf7dbed?w=400&q=80",
            Category.SPORTS, Badge.NEW),
        Product(18, "Yoga Mat Premium",   "Antiderrapante · 6 mm",                99.0,
            "https://images.unsplash.com/photo-1601925228008-37f79e9e9f55?w=400&q=80",
            Category.SPORTS, Badge.PROMO),

        // ── Casa ─────────────────────────────────────────────────────
        Product(19, "Cafeteira Elétrica", "1,2 L · 800 W · timer",              179.0,
            "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?w=400&q=80",
            Category.HOME, Badge.HOT),
        Product(20, "Luminária LED",      "Dimmer · 3 tons de luz",               89.0,
            "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?w=400&q=80",
            Category.HOME),
        Product(21, "Tapete Turco",       "200×300 cm · 100% lã",               549.0,
            "https://images.unsplash.com/photo-1600166898405-da9535204843?w=400&q=80",
            Category.HOME, Badge.NEW),
        Product(22, "Kit Organização",    "6 peças · modular",                   129.0,
            "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=400&q=80",
            Category.HOME, Badge.PROMO)
    )
}