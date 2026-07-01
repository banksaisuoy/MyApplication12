package com.example.myapplication.data

object ItemRepository {
    fun getItems(): List<Item> {
        return listOf(
            Item("1", "Premium Wireless Headphones", "Noise-cancelling over-ear headphones.", 299.99),
            Item("2", "Smartphone Pro Max", "Latest generation smartphone with pro camera.", 1099.00),
            Item("3", "Ultra HD Smart TV", "55-inch 4K UHD smart TV with vibrant colors.", 499.50),
            Item("4", "Mechanical Keyboard", "RGB mechanical keyboard with tactile switches.", 129.99),
            Item("5", "Ergonomic Office Chair", "Adjustable chair with lumbar support.", 199.00),
            Item("6", "Fitness Tracker", "Water-resistant tracker with heart rate monitor.", 59.95),
            Item("7", "Portable Power Bank", "20000mAh high-capacity portable charger.", 39.99),
            Item("8", "Bluetooth Speaker", "Waterproof portable speaker with deep bass.", 79.99),
            Item("9", "Smart Home Hub", "Voice-controlled hub for smart home devices.", 89.00),
            Item("10", "Coffee Maker", "Programmable drip coffee maker.", 45.00)
        )
    }
}
