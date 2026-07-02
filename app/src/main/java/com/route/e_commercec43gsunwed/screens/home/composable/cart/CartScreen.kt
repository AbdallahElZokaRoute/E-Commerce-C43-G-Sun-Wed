package com.route.e_commercec43gsunwed.screens.home.composable.cart

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.route.e_commercec43gsunwed.LocalNavController
import com.route.e_commercec43gsunwed.R
import com.route.e_commercec43gsunwed.screens.home.CartViewModel

@Composable
fun CartScreen(
    modifier: Modifier = Modifier,
    cartViewModel: CartViewModel
) {
    val state = cartViewModel.states.collectAsStateWithLifecycle()
    val navController = LocalNavController.current

    CartScreenContent(
        state = state.value,
        onAction = { cartViewModel.handleAction(it) },
        onBackClick = { navController.popBackStack() },
        modifier = modifier
    )
}

@Composable
fun CartScreenContent(
    state: CartContract.States,
    onAction: (CartContract.Actions) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val items = state.cartItems
    val colorScheme = MaterialTheme.colorScheme

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.outline_arrow_back_24),
                    contentDescription = "back",
                    modifier = Modifier.clickable { onBackClick() }
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    "My Cart", fontSize = 20.sp, fontWeight = FontWeight.Bold,
                    color = colorScheme.onBackground
                )
            }
        }
    ) { paddingValues ->
        if (items.isEmpty()) {
            Box(
                modifier = modifier.fillMaxSize().padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("Your cart is empty!", fontSize = 18.sp, color = colorScheme.onBackground)
            }
        } else {
            Column(modifier = modifier.fillMaxSize().padding(paddingValues)) {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(items) { cartItem ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = colorScheme.onSecondary
                            ),
                            elevation = CardDefaults.cardElevation(2.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AsyncImage(
                                    model = cartItem.product?.imageCover,
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(80.dp)
                                        .padding(4.dp),
                                    contentScale = androidx.compose.ui.layout.ContentScale.Crop
                                )
                                Spacer(Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        cartItem.product?.title ?: "",
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 2,
                                        fontSize = 14.sp,
                                        color = colorScheme.onBackground
                                    )
                                    Text(
                                        "${cartItem.price} EGP",
                                        fontSize = 13.sp,
                                        color = colorScheme.primary
                                    )
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(onClick = {
                                        onAction(
                                            CartContract.Actions.DecreaseQuantity(
                                                cartItemId = cartItem.id ?: "",
                                                currentCount = cartItem.count ?: 1
                                            )
                                        )
                                    }) {
                                        Icon(
                                            painter = painterResource(R.drawable.outline_auto_delete_24),
                                            contentDescription = "decrease",
                                            tint = colorScheme.primary
                                        )
                                    }
                                    Text(
                                        "${cartItem.count}",
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = colorScheme.onBackground
                                    )
                                    IconButton(onClick = {
                                        onAction(
                                            CartContract.Actions.IncreaseQuantity(
                                                cartItemId = cartItem.id ?: "",
                                                currentCount = cartItem.count ?: 1
                                            )
                                        )
                                    }) {
                                        Icon(
                                            painter = painterResource(R.drawable.ic_add_cart),
                                            contentDescription = "increase",
                                            tint = colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                val total = state.totalPrice
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = colorScheme.primary)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Total", color = colorScheme.onPrimary,
                            fontSize = 18.sp, fontWeight = FontWeight.Bold
                        )
                        Text(
                            "$total EGP", color = colorScheme.onPrimary,
                            fontSize = 18.sp, fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
