package com.example.myapplication

object MockData {
    fun getDestinations(): List<Destination> {
        return listOf(
            Destination(
                1,
                "Bali, Indonesia",
                "Explore the beautiful beaches, lush rice terraces, and rich culture of Bali. A tropical paradise that offers something for everyone, from serene temples to vibrant nightlife.",
                4.8f,
                "#FF7043" // Coral
            ),
            Destination(
                2,
                "Santorini, Greece",
                "Famous for its stunning sunsets, whitewashed buildings, and crystal-clear waters. Santorini is the perfect romantic getaway with breathtaking caldera views.",
                4.9f,
                "#42A5F5" // Blue
            ),
            Destination(
                3,
                "Kyoto, Japan",
                "Step back in time in Kyoto, home to classic Buddhist temples, as well as gardens, imperial palaces, Shinto shrines, and traditional wooden houses.",
                4.7f,
                "#AB47BC" // Purple
            ),
            Destination(
                4,
                "Machu Picchu, Peru",
                "An Incan citadel set high in the Andes Mountains in Peru. Renowned for its sophisticated dry-stone walls that fuse huge blocks without mortar.",
                4.9f,
                "#66BB6A" // Green
            ),
            Destination(
                5,
                "Banff, Canada",
                "Banff National Park offers majestic mountains, turquoise glacial lakes, a picture-perfect mountain town and village, abundant wildlife and scenic drives.",
                4.8f,
                "#26C6DA" // Teal
            )
        )
    }
}
