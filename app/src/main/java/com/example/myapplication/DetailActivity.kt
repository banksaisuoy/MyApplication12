package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val destination = intent.getSerializableExtra(EXTRA_DESTINATION) as? Destination

        if (destination != null) {
            binding.collapsingToolbar.title = destination.name
            binding.detailDescriptionTextView.text = destination.description
            binding.detailRatingTextView.text = "⭐ ${destination.rating} Rating"

            try {
                binding.headerImageView.setBackgroundColor(Color.parseColor(destination.colorString))
            } catch (e: Exception) {
                binding.headerImageView.setBackgroundColor(Color.GRAY)
            }
        }
    }

    companion object {
        const val EXTRA_DESTINATION = "extra_destination"
    }
}