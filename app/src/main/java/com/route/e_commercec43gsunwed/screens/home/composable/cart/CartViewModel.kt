package com.route.e_commercec43gsunwed.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.route.domain.model.Result
import com.route.domain.usecases.cart.AddToCartUseCase
import com.route.domain.usecases.cart.GetCartUseCase
import com.route.domain.usecases.cart.RemoveFromCartUseCase
import com.route.domain.usecases.cart.UpdateCartQuantityUseCase
import com.route.e_commercec43gsunwed.screens.home.composable.cart.CartContract
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val addToCartUseCase: AddToCartUseCase,
    private val removeFromCartUseCase: RemoveFromCartUseCase,
    private val updateCartQuantityUseCase: UpdateCartQuantityUseCase,
    private val getCartUseCase: GetCartUseCase
) : ViewModel(), CartContract.ViewModel {

    private val _states = MutableStateFlow(CartContract.States())
    override val states: StateFlow<CartContract.States> get() = _states

    init {
        getCart()
    }

    override fun handleAction(action: CartContract.Actions) {
        when (action) {
            is CartContract.Actions.AddToCart -> addToCart(action.productId)
            is CartContract.Actions.RemoveFromCart -> removeFromCart(action.cartItemId)
            is CartContract.Actions.IncreaseQuantity -> updateQuantity(action.cartItemId, action.currentCount + 1)
            is CartContract.Actions.DecreaseQuantity -> {
                if (action.currentCount > 1)
                    updateQuantity(action.cartItemId, action.currentCount - 1)
                else
                    removeFromCart(action.cartItemId)
            }
        }
    }

    private fun getCart() {
        viewModelScope.launch {
            getCartUseCase.invoke().collect { result ->
                when (result) {
                    is Result.Success -> {
                        _states.value = _states.value.copy(
                            cartItems = result.data?.data?.products ?: emptyList(),
                            totalPrice = result.data?.data?.totalCartPrice ?: 0
                        )
                    }
                    is Result.Error -> {}
                }
            }
        }
    }

    private fun addToCart(productId: String) {
        viewModelScope.launch {
            addToCartUseCase.invoke(productId).collect { result ->
                when (result) {
                    is Result.Success -> getCart()
                    is Result.Error -> {}
                }
            }
        }
    }

    private fun removeFromCart(cartItemId: String) {
        viewModelScope.launch {
            removeFromCartUseCase.invoke(cartItemId).collect { result ->
                when (result) {
                    is Result.Success -> getCart()
                    is Result.Error -> {}
                }
            }
        }
    }

    private fun updateQuantity(cartItemId: String, count: Int) {
        viewModelScope.launch {
            updateCartQuantityUseCase.invoke(cartItemId, count).collect { result ->
                when (result) {
                    is Result.Success -> getCart()
                    is Result.Error -> {}
                }
            }
        }
    }
}