package com.route.domain.usecases.cart

import com.route.domain.repository.CartRepository
import javax.inject.Inject

class RemoveFromCartUseCase @Inject constructor(
    private val repository: CartRepository
) {
    suspend fun invoke(cartItemId: String) = repository.removeFromCart(cartItemId)
}