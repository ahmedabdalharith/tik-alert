package apps.projectegy.tikalert.ui.screens.store

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.ui.navigation.Screen
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.viewmodels.StoreCartViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoreCartScreen(
    navController: NavController,
    viewModel: StoreCartViewModel = koinViewModel()
) {
    val cartState by viewModel.cartState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Shopping Cart") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.Delete, "Back")
                    }
                }
            )
        }
    ) { padding ->
        when (val state = cartState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            is UiState.Error -> Box(Modifier.fillMaxSize().padding(16.dp)) {
                Text(state.message, color = MaterialTheme.colorScheme.error)
            }
            is UiState.Success -> {
                val cart = state.data
                
                Column(modifier = Modifier.fillMaxSize().padding(padding)) {
                    if (cart.items.isEmpty()) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Your cart is empty")
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(cart.items) { item ->
                                CartItemCard(
                                    item = item,
                                    onRemove = { viewModel.removeCartItem(item.id) }
                                )
                            }

                            item {
                                Divider(modifier = Modifier.padding(vertical = 16.dp))
                            }

                            item {
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    PriceRow("Subtotal", cart.subtotal, cart.currency)
                                    if (cart.discount > 0) {
                                        PriceRow("Discount", -cart.discount, cart.currency, color = MaterialTheme.colorScheme.primary)
                                    }
                                    Divider()
                                    PriceRow("Total", cart.total, cart.currency, MaterialTheme.typography.titleLarge)
                                }
                            }
                        }

                        Button(
                            onClick = { navController.navigate(Screen.StoreCheckout) },
                            modifier = Modifier.fillMaxWidth().padding(16.dp)
                        ) {
                            Text("Proceed to Checkout")
                        }
                    }
                }
            }
            else -> {}
        }
    }
}

@Composable
private fun CartItemCard(
    item: apps.projectegy.tikalert.data.models.CartItemDto,
    onRemove: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(item.videoName, style = MaterialTheme.typography.titleMedium)
                Text("${item.discountedPrice ?: item.price}", style = MaterialTheme.typography.bodyLarge)
            }
            IconButton(onClick = onRemove) {
                Icon(Icons.Default.Delete, "Remove")
            }
        }
    }
}

@Composable
private fun PriceRow(
    label: String,
    amount: Double,
    currency: String,
    textStyle: TextStyle = MaterialTheme.typography.bodyLarge,
    color: Color = MaterialTheme.colorScheme.onSurface
) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = textStyle, color = color)
        Text("$currency $amount", style = textStyle, color = color)
    }
}
