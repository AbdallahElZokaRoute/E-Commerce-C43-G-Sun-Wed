package com.route.e_commercec43gsunwed.screens.home.composable.wishlist

import com.route.domain.model.products.ProductItem
import kotlinx.coroutines.flow.StateFlow

class WishlistContract {

    data class States(
        val wishlistItems: List<ProductItem> = emptyList()
    )

    sealed class Actions {
        data class AddToWishlist(val product: ProductItem) : Actions()
        data class RemoveFromWishlist(val product: ProductItem) : Actions()
    }

    interface ViewModel {
        val states: StateFlow<States>
        fun handleAction(action: Actions)
    }
}