package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = DashboardAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        val features = listOf(
            PremiumFeature("1", "Advanced Analytics", "Deep dive into your data with our powerful analytics engine.", android.R.drawable.ic_menu_sort_by_size),
            PremiumFeature("2", "Cloud Sync", "Seamlessly sync your data across all your devices in real-time.", android.R.drawable.ic_menu_upload),
            PremiumFeature("3", "Priority Support", "Get instant help from our dedicated team of experts 24/7.", android.R.drawable.ic_menu_help),
            PremiumFeature("4", "Customization", "Tailor the experience to perfectly match your brand.", android.R.drawable.ic_menu_edit),
            PremiumFeature("5", "Unlimited Storage", "Never worry about running out of space again.", android.R.drawable.ic_menu_gallery)
        )

        adapter.submitList(features)
    }
}
