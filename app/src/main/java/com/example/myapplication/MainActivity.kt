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

        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        val mockData = (1..25).map {
            FeedItem(
                id = it,
                name = "User $it",
                time = "${it}m ago",
                content = "This is a beautifully styled piece of content meant to represent real feed activity. It demonstrates proper text wrapping and UI design with shadows and rounded corners."
            )
        }

        val adapter = FeedAdapter(mockData)
        binding.recyclerView.adapter = adapter
    }
}
