package apps.projectegy.tikalert.ui.screens.store

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.ui.navigation.Screen
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.viewmodels.StoreCatalogViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoreCatalogScreen(
    navController: NavController,
    viewModel: StoreCatalogViewModel = koinViewModel()
) {
    val categoriesState by viewModel.categoriesState.collectAsState()
    val videosState by viewModel.videosState.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Store") },
                actions = {
                    IconButton(onClick = { navController.navigate(Screen.StoreCart) }) {
                        Icon(Icons.Default.ShoppingCart, "Cart")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            // Categories
            when (val state = categoriesState) {
                is UiState.Success -> {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        items(state.data) { category ->
                            FilterChip(
                                selected = selectedCategory == category.id,
                                onClick = { viewModel.selectCategory(category.id) },
                                label = { Text(category.name) }
                            )
                        }
                    }
                }
                else -> {}
            }

            // Videos Grid
            when (val state = videosState) {
                is UiState.Loading -> Box(modifier = Modifier.fillMaxSize()) {
                    CircularProgressIndicator()
                }
                is UiState.Error -> Text(
                    state.message,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(16.dp)
                )
                is UiState.Success -> {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(state.data.videos) { video ->
                            VideoCard(
                                video = video,
                                onClick = {
                                    navController.navigate(Screen.StoreVideoDetail(video.id))
                                }
                            )
                        }
                    }
                }
                else -> {}
            }
        }
    }
}

@Composable
private fun VideoCard(video: apps.projectegy.tikalert.data.models.StoreVideoDto, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Text(video.name, style = MaterialTheme.typography.titleSmall, maxLines = 2)
            Spacer(Modifier.height(4.dp))
            Text(
                "${video.currency} ${video.discountedPrice ?: video.price}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            if (video.discountedPrice != null) {
                Text(
                    "${video.currency} ${video.price}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.outline
                )
            }
        }
    }
}
