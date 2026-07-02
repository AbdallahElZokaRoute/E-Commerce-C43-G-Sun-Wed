package com.route.domain.usecases.cart

import com.route.domain.repository.CartRepository
import javax.inject.Inject

class UpdateCartQuantityUseCase @Inject constructor(
    private val repository: CartRepository
) {
    suspend fun invoke(cartItemId: String, count: Int) = repository.updateQuantity(cartItemId, count)
}