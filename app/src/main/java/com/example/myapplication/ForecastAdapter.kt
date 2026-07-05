package com.example.myapplication

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.ItemForecastBinding

class ForecastAdapter(private var items: List<ForecastItem>) : RecyclerView.Adapter<ForecastAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemForecastBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemForecastBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.dayTextView.text = item.day
        holder.binding.forecastConditionTextView.text = item.condition
        holder.binding.forecastTempTextView.text = item.temperature
    }

    override fun getItemCount() = items.size

    fun updateData(newItems: List<ForecastItem>) {
        items = newItems
        notifyDataSetChanged()
    }
}
