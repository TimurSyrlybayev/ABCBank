package com.example.abcbank.presentation.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.abcbank.databinding.ItemPageBinding
import com.example.abcbank.domain.models.Page

class ImagePagerAdapter : ListAdapter<Page, ImagePagerAdapter.PageViewHolder>(ImagePagerDiffCallback()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PageViewHolder {
        val binding = ItemPageBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PageViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: PageViewHolder,
        position: Int
    ) {
        val page = getItem(position)
        holder.bind(page)
    }

    class PageViewHolder(private val binding: ItemPageBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(page: Page) {
            binding.ivCarouselImage.setImageResource(page.imageRes)
        }
    }
}

class ImagePagerDiffCallback : DiffUtil.ItemCallback<Page>() {
    override fun areItemsTheSame(
        oldItem: Page,
        newItem: Page
    ): Boolean {
        return oldItem == newItem
    }

    override fun areContentsTheSame(
        oldItem: Page,
        newItem: Page
    ): Boolean {
        return oldItem == newItem
    }
}