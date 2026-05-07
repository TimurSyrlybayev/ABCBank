package com.example.abcbank.presentation.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.abcbank.R
import com.example.abcbank.domain.models.PageStatistics

class StatisticsAdapter(
    private val statistics: List<PageStatistics>
) : RecyclerView.Adapter<StatisticsAdapter.StatisticsViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StatisticsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_statistics, parent, false)
        return StatisticsViewHolder(view)
    }

    override fun onBindViewHolder(holder: StatisticsViewHolder, position: Int) {
        val stat = statistics[position]
        holder.bind(stat)
    }

    override fun getItemCount(): Int = statistics.size

    class StatisticsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val pageTitle: TextView = itemView.findViewById(R.id.tv_page_title)
        private val characterStats: TextView = itemView.findViewById(R.id.tv_character_stats)

        fun bind(stat: PageStatistics) {
            pageTitle.text = "List ${stat.pageNumber} (${stat.itemCount} items)"

            val statsText = stat.topCharacters.joinToString("\n") {
                "${it.character} = ${it.count}"
            }
            characterStats.text = statsText
        }
    }
}