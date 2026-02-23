package com.example.loginext.ui.orders

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class Order(
    val id: String,
    val restaurantName: String,
    val items: String,
    val total: String,
    val status: OrderStatus,
    val date: String,
    val imageUrl: String
)

enum class OrderStatus(val label: String, val color: Long) {
    DELIVERED("Delivered", 0xFF4CAF50),
    IN_PROGRESS("In Progress", 0xFFF4A31B),
    CANCELLED("Cancelled", 0xFFE53935)
}

class OrderViewModel : ViewModel() {

    private val sampleOrders = listOf(
        Order("ord1", "Bamsu Restaurant", "Rice Bowl, Miso Soup", "$12.50", OrderStatus.DELIVERED, "Feb 20, 2026", "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=400"),
        Order("ord2", "B'Fresh Coffee", "Latte, Blueberry Muffin", "$8.00", OrderStatus.DELIVERED, "Feb 18, 2026", "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?w=400"),
        Order("ord3", "Burger Stop", "Cheeseburger, Fries, Cola", "$15.90", OrderStatus.IN_PROGRESS, "Feb 23, 2026", "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=400"),
        Order("ord4", "Sakura Sushi", "Salmon Roll x2, Miso Soup", "$22.00", OrderStatus.DELIVERED, "Feb 15, 2026", "https://images.unsplash.com/photo-1617196034183-421b4040ed20?w=400"),
        Order("ord5", "Pasta Empire", "Carbonara, Garlic Bread", "$14.50", OrderStatus.CANCELLED, "Feb 10, 2026", "https://images.unsplash.com/photo-1551183053-bf91798d9f1d?w=400")
    )

    private val _orders = MutableStateFlow<List<Order>>(sampleOrders)
    val orders: StateFlow<List<Order>> = _orders
}
