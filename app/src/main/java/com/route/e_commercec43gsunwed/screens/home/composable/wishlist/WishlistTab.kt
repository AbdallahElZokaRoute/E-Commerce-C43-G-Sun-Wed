package com.route.e_commercec43gsunwed.screens.home.composable.wishlist

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.route.e_commercec43gsunwed.utils.ProductCard

@Composable
fun WishlistTab(
    modifier: Modifier = Modifier,
    wishlistViewModel: WishlistViewModel
) {
    val state = wishlistViewModel.states.collectAsStateWithLifecycle()
    val items = state.value.wishlistItems

    if (items.isEmpty()) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Wishlist is empty!",
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    } else {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(items) { product ->
                ProductCard(
                    product = product,
                    onProductClick = {},
                    onAddCartClick = {},
                    onAddWishlistClick = {
                        wishlistViewModel.handleAction(
                            WishlistContract.Actions.RemoveFromWishlist(product)
                        )
                    }
                )
            }
        }
    }
}