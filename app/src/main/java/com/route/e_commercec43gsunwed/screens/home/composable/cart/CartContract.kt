package com.route.e_commercec43gsunwed.screens.home.composable.cart

import com.route.domain.model.cart.CartProductItem
import kotlinx.coroutines.flow.StateFlow

class CartContract {

    data class States(
        val cartItems: List<CartProductItem> = emptyList(),
        val totalPrice: Int = 0
    )

    sealed class Actions {
        data class AddToCart(val productId: String) : Actions()
        data class RemoveFromCart(val cartItemId: String) : Actions()
        data class IncreaseQuantity(val cartItemId: String, val currentCount: Int) : Actions()
        data class DecreaseQuantity(val cartItemId: String, val currentCount: Int) : Actions()
    }

    interface ViewModel {
        val states: StateFlow<States>
        fun handleAction(action: Actions)
    }
}