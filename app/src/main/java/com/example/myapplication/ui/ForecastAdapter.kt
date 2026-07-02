package com.example.myapplication.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.data.Forecast
import com.example.myapplication.databinding.ItemForecastBinding

class ForecastAdapter(private var forecasts: List<Forecast> = emptyList()) :
    RecyclerView.Adapter<ForecastAdapter.ForecastViewHolder>() {

    fun submitList(newForecasts: List<Forecast>) {
        forecasts = newForecasts
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ForecastViewHolder {
        val binding = ItemForecastBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ForecastViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ForecastViewHolder, position: Int) {
        holder.bind(forecasts[position])
    }

    override fun getItemCount(): Int = forecasts.size

    inner class ForecastViewHolder(private val binding: ItemForecastBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(forecast: Forecast) {
            binding.tvDay.text = forecast.day
            binding.tvForecastCondition.text = forecast.condition
            binding.tvHighLow.text = "${forecast.temperatureHigh.toInt()}° / ${forecast.temperatureLow.toInt()}°"
        }
    }
}
