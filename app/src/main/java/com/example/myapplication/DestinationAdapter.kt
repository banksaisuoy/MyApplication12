package com.example.myapplication

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.ItemDestinationBinding

class DestinationAdapter(
    private val destinations: List<Destination>,
    private val onDestinationClick: (Destination) -> Unit
) : RecyclerView.Adapter<DestinationAdapter.DestinationViewHolder>() {

    inner class DestinationViewHolder(private val binding: ItemDestinationBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(destination: Destination) {
            binding.nameTextView.text = destination.name
            binding.descriptionTextView.text = destination.description
            binding.ratingTextView.text = "⭐ ${destination.rating}"

            // Mock breathtaking image by using a solid color block
            try {
                binding.destinationImageView.setBackgroundColor(Color.parseColor(destination.colorString))
            } catch (e: Exception) {
                binding.destinationImageView.setBackgroundColor(Color.GRAY)
            }

            binding.root.setOnClickListener {
                onDestinationClick(destination)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DestinationViewHolder {
        val binding = ItemDestinationBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DestinationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DestinationViewHolder, position: Int) {
        holder.bind(destinations[position])
    }

    override fun getItemCount(): Int = destinations.size
}