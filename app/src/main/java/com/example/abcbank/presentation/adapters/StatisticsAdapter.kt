package com.example.abcbank.presentation.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.abcbank.R
import com.example.abcbank.databinding.ItemStatisticsBinding
import com.example.abcbank.domain.models.PageStatistics

class StatisticsAdapter :
    ListAdapter<PageStatistics, StatisticsAdapter.StatisticsViewHolder>(StatisticsDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StatisticsViewHolder {
        val binding = ItemStatisticsBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return StatisticsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StatisticsViewHolder, position: Int) {
        val stat = getItem(position)
        holder.bind(stat)
    }

    class StatisticsViewHolder(private val binding: ItemStatisticsBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(stat: PageStatistics) {
            binding.tvPageTitle.text = binding.root.context.getString(
                R.string.statistics_title,
                stat.pageNumber,
                stat.itemCount
            )

            val statsText = stat.topCharacters.joinToString("\n") {
                "${it.character} = ${it.count}"
            }

            binding.tvCharacterStats.text = statsText
        }
    }
}

class StatisticsDiffCallback : DiffUtil.ItemCallback<PageStatistics>() {
    override fun areItemsTheSame(
        oldItem: PageStatistics,
        newItem: PageStatistics
    ): Boolean {
        return oldItem == newItem
    }

    override fun areContentsTheSame(
        oldItem: PageStatistics,
        newItem: PageStatistics
    ): Boolean {
        return oldItem == newItem
    }
}