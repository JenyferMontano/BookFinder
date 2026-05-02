package com.example.bookfinder.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.bookfinder.R
import com.example.bookfinder.data.model.BookItem
import com.example.bookfinder.databinding.ItemBookBinding

class BooksAdapter(
    private val onClick: (BookItem) -> Unit
) : ListAdapter<BookItem, BooksAdapter.BookViewHolder>(DiffCallback()) {

    inner class BookViewHolder(
        private val binding: ItemBookBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(book: BookItem) {
            val info = book.volumeInfo

            binding.tvTitle.text = info.title ?: "Sin título"
            binding.tvAuthors.text = info.authors?.joinToString(", ") ?: "Autor desconocido"
            binding.tvDate.text = info.publishedDate ?: "Fecha desconocida"
            binding.tvPages.text = if (info.pageCount != null) {
                "${info.pageCount} páginas"
            } else {
                "Páginas no disponibles"
            }

            val imageUrl = info.imageLinks?.thumbnail
                ?.replace("http://", "https://")

            Glide.with(binding.root.context)
                .load(imageUrl)
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background)
                .into(binding.imgCover)

            binding.root.setOnClickListener {
                onClick(book)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return BookViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<BookItem>() {
        override fun areItemsTheSame(oldItem: BookItem, newItem: BookItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: BookItem, newItem: BookItem): Boolean {
            return oldItem == newItem
        }
    }
}