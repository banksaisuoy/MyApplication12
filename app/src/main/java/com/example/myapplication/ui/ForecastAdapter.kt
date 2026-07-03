package com.example.myapplication.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.data.ForecastItem
import com.example.myapplication.data.WeatherCondition
import com.example.myapplication.databinding.ItemForecastBinding

class ForecastAdapter(private var forecastList: List<ForecastItem> = listOf()) :
    RecyclerView.Adapter<ForecastAdapter.ForecastViewHolder>() {

    fun submitList(list: List<ForecastItem>) {
        forecastList = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ForecastViewHolder {
        val binding = ItemForecastBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ForecastViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ForecastViewHolder, position: Int) {
        holder.bind(forecastList[position])
    }

    override fun getItemCount() = forecastList.size

    inner class ForecastViewHolder(private val binding: ItemForecastBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ForecastItem) {
            binding.tvDay.text = item.dayOfWeek
            binding.tvTempRange.text = "${item.minTemp.toInt()}° / ${item.maxTemp.toInt()}°"
            val iconRes = when (item.condition) {
                WeatherCondition.CLEAR -> R.drawable.ic_sun
                WeatherCondition.CLOUDY -> R.drawable.ic_cloud
                WeatherCondition.RAINY -> R.drawable.ic_rain
            }
            binding.ivWeatherIcon.setImageResource(iconRes)
        }
    }
}
