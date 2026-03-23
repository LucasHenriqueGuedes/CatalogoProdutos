package com.example.catalogoprodutos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.catalogoprodutos.databinding.ItemProductBinding
import java.text.NumberFormat
import java.util.Locale

class ProductAdapter(
    private val onAddClick: (Product) -> Unit
) : ListAdapter<Product, ProductAdapter.ProductViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ProductViewHolder(
        private val binding: ItemProductBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val currencyFormat = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))

        fun bind(product: Product) {
            binding.tvName.text        = product.name
            binding.tvDescription.text = product.description
            binding.tvPrice.text       = currencyFormat.format(product.price)

            // Carrega imagem real com Glide
            Glide.with(binding.ivProduct.context)
                .load(product.imageUrl)
                .transition(DrawableTransitionOptions.withCrossFade())
                .placeholder(R.drawable.ic_launcher_foreground)
                .error(R.drawable.ic_launcher_foreground)
                .centerCrop()
                .into(binding.ivProduct)

            // Badge
            if (product.badge != null) {
                binding.chipBadge.visibility = View.VISIBLE
                binding.chipBadge.text       = product.badge.label

                val bgColor = when (product.badge) {
                    Badge.NEW   -> R.color.badge_new_bg
                    Badge.HOT   -> R.color.badge_hot_bg
                    Badge.PROMO -> R.color.badge_promo_bg
                }
                val txtColor = when (product.badge) {
                    Badge.NEW   -> R.color.badge_new_text
                    Badge.HOT   -> R.color.badge_hot_text
                    Badge.PROMO -> R.color.badge_promo_text
                }
                binding.chipBadge.setChipBackgroundColorResource(bgColor)
                binding.chipBadge.setTextColor(binding.root.context.getColor(txtColor))
            } else {
                binding.chipBadge.visibility = View.GONE
            }

            binding.btnAdd.setOnClickListener { onAddClick(product) }
        }
    }

    object DiffCallback : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(old: Product, new: Product) = old.id == new.id
        override fun areContentsTheSame(old: Product, new: Product) = old == new
    }
}