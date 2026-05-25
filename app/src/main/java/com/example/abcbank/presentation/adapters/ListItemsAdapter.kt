package com.example.abcbank.presentation.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.abcbank.R
import com.example.abcbank.databinding.ItemListBinding
import com.example.abcbank.domain.models.ListItem

class ListItemsAdapter(
    private val imageRes: Int,
): ListAdapter<ListItem, ListItemsAdapter.ListItemViewHolder>(ListItemsDiffCallback()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ListItemViewHolder {

        val binding = ItemListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ListItemViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ListItemViewHolder,
        position: Int
    ) {
        val item = getItem(position)
        holder.bind(item, imageRes)
    }

    fun filter(query: String) {
//        filteredItems = if (query.isEmpty()) {
//            allItems
//        } else {
//            allItems.filter { item ->
//                item.title.contains(query, ignoreCase = true) ||
//                        item.subtitle.contains(query, ignoreCase = true)
//            }
//        }
//        notifyDataSetChanged()
    }

    class ListItemViewHolder(private val binding: ItemListBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ListItem, imageRes: Int) {
            binding.ivItemImage.setImageResource(imageRes)
            binding.tvItemTitle.text = item.title
            binding.tvItemSubtitle.text = item.subtitle
        }
    }
}

class ListItemsDiffCallback : DiffUtil.ItemCallback<ListItem>() {
    override fun areItemsTheSame(
        oldItem: ListItem,
        newItem: ListItem
    ): Boolean {
        return oldItem == newItem
    }

    override fun areContentsTheSame(
        oldItem: ListItem,
        newItem: ListItem
    ): Boolean {
        return oldItem == newItem
    }
}