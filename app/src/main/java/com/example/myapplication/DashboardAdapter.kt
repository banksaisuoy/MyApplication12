package com.example.myapplication

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.ItemPremiumFeatureBinding

class DashboardAdapter : ListAdapter<PremiumFeature, DashboardAdapter.ViewHolder>(DiffCallback) {

    class ViewHolder(private val binding: ItemPremiumFeatureBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(feature: PremiumFeature) {
            binding.tvFeatureTitle.text = feature.title
            binding.tvFeatureDescription.text = feature.description
            binding.ivIcon.setImageResource(feature.iconRes)

            binding.root.setOnClickListener {
                Toast.makeText(binding.root.context, "Activating ${feature.title}...", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPremiumFeatureBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object DiffCallback : DiffUtil.ItemCallback<PremiumFeature>() {
        override fun areItemsTheSame(oldItem: PremiumFeature, newItem: PremiumFeature): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: PremiumFeature, newItem: PremiumFeature): Boolean {
            return oldItem == newItem
        }
    }
}
