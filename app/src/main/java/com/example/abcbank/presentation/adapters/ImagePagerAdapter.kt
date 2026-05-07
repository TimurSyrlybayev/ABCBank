package com.example.abcbank.presentation.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.example.abcbank.R
import com.example.abcbank.domain.models.Page

class ImagePagerAdapter(
    private val pages: List<Page>
): RecyclerView.Adapter<ImagePagerAdapter.PageViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_page, parent, false)
        return PageViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: PageViewHolder,
        position: Int
    ) {
        val page = pages[position]
        holder.imageView.setImageResource(page.imageRes)
    }

    override fun getItemCount(): Int = pages.size

    class PageViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.iv_carousel_image)
    }
}