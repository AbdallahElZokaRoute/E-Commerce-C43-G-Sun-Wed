package com.route.data.mapper.cart

import com.route.data.mapper.products.toDomainProduct
import com.route.data.model.cart.CartDataDM
import com.route.data.model.cart.CartProductItemDM
import com.route.data.model.cart.CartResponseDM
import com.route.domain.model.cart.CartData
import com.route.domain.model.cart.CartProductItem
import com.route.domain.model.cart.CartResponse
import kotlin.collections.map

fun CartResponseDM.toDomainEntity() = CartResponse(
    status = status,
    message = message,
    numOfCartItems = numOfCartItems,
    cartId = cartId,
    data = data?.toDomainEntity()
)

fun CartDataDM.toDomainEntity() = CartData(
    id = id,
    cartOwner = cartOwner,
    products = products?.map { it.toDomainEntity() },
    totalCartPrice = totalCartPrice
)

fun CartProductItemDM.toDomainEntity() = CartProductItem(
    count = count,
    id = product?.id,
    product = product?.toDomainProduct(),
    price = price
)