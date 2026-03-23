package com.example.catalogoprodutos

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.catalogoprodutos.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: ProductAdapter

    private val navToCategory = mapOf(
        R.id.nav_electronics to Category.ELECTRONICS,
        R.id.nav_clothes      to Category.CLOTHES,
        R.id.nav_books        to Category.BOOKS,
        R.id.nav_sports       to Category.SPORTS,
        R.id.nav_home         to Category.HOME
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        adapter = ProductAdapter { product ->
            Snackbar.make(
                binding.root,
                "\"${product.name}\" adicionado ao carrinho!",
                Snackbar.LENGTH_SHORT
            ).setAnchorView(binding.bottomNav).show()
        }

        binding.rvProducts.layoutManager = GridLayoutManager(this, 2)
        binding.rvProducts.adapter = adapter
        binding.rvProducts.setHasFixedSize(true)

        binding.bottomNav.setOnItemSelectedListener { item ->
            val category = navToCategory[item.itemId] ?: return@setOnItemSelectedListener false
            loadCategory(category)
            true
        }

        loadCategory(Category.ELECTRONICS)
    }

    private fun loadCategory(category: Category) {
        binding.toolbar.title = category.label
        adapter.submitList(ProductRepository.getByCategory(category))
        binding.rvProducts.scrollToPosition(0)
    }
}