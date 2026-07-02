package com.route.e_commercec43gsunwed.screens.home.composable.wishlist

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class WishlistViewModel @Inject constructor() : ViewModel(), WishlistContract.ViewModel {

    private val _states = MutableStateFlow(WishlistContract.States())
    override val states: StateFlow<WishlistContract.States> get() = _states

    override fun handleAction(action: WishlistContract.Actions) {
        when (action) {
            is WishlistContract.Actions.AddToWishlist -> {
                val current = _states.value.wishlistItems
                if (current.none { it.id == action.product.id }) {
                    _states.value = _states.value.copy(
                        wishlistItems = current + action.product
                    )
                }
            }
            is WishlistContract.Actions.RemoveFromWishlist -> {
                _states.value = _states.value.copy(
                    wishlistItems = _states.value.wishlistItems
                        .filter { it.id != action.product.id }
                )
            }
        }
    }


    fun isInWishlist(productId: String?): Boolean {
        return _states.value.wishlistItems.any { it.id == productId }
    }
}