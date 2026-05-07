package com.example.abcbank.presentation.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.abcbank.R
import com.example.abcbank.domain.models.ListItem

class ListItemsAdapter(
    private var imageRes: Int,
    private var items: List<ListItem>
): RecyclerView.Adapter<ListItemsAdapter.ListItemViewHolder>() {
    private var allItems: List<ListItem> = items
    private var filteredItems: List<ListItem> = items

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ListItemViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_list, parent, false)
        return ListItemViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ListItemViewHolder,
        position: Int
    ) {
        val item = filteredItems[position]
        holder.imageView.setImageResource(imageRes)
        holder.titleView.text = item.title
        holder.subtitleView.text = item.subtitle
    }

    override fun getItemCount(): Int = filteredItems.size

    fun updateItems(newImageRes: Int, newItems: List<ListItem>) {
        imageRes = newImageRes
        allItems = newItems
        filteredItems = newItems
        notifyDataSetChanged()
    }

    fun filter(query: String) {
        filteredItems = if (query.isEmpty()) {
            allItems
        } else {
            allItems.filter { item ->
                item.title.contains(query, ignoreCase = true) ||
                        item.subtitle.contains(query, ignoreCase = true)
            }
        }
        notifyDataSetChanged()
    }

    class ListItemViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.iv_item_image)
        val titleView: TextView = itemView.findViewById(R.id.tv_item_title)
        val subtitleView: TextView = itemView.findViewById(R.id.tv_item_subtitle)
    }
}