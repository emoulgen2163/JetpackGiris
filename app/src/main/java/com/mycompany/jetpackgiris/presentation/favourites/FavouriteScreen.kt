package com.mycompany.jetpackgiris.presentation.favourites

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mycompany.jetpackgiris.data.model.Product
import com.mycompany.jetpackgiris.presentation.components.FavouriteItem

@Composable
fun FavouriteScreen(modifier: Modifier = Modifier, innerPaddingValues: PaddingValues = PaddingValues(), favouriteViewModel: FavouriteViewModel = hiltViewModel()) {
    val favouriteList = favouriteViewModel.product.collectAsStateWithLifecycle().value.products

    FavouriteContent(modifier, innerPaddingValues, favouriteList) {
        favouriteViewModel.deleteProduct(it)
    }

}

@Composable
fun FavouriteContent(
    modifier: Modifier = Modifier,
    innerPaddingValues: PaddingValues = PaddingValues(),
    favouriteList: List<Product>,
    deleteFavourite: (Product) -> Unit
) {
    LazyColumn(modifier.fillMaxSize().background(Color.White).padding(innerPaddingValues)) {
        items(favouriteList){
            FavouriteItem(Modifier, it.title){
                deleteFavourite(it)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FavouriteScreenPreview(modifier: Modifier = Modifier) {
    MaterialTheme {
        FavouriteContent(modifier,  favouriteList = listOf(
            Product(1, "Simitçi"),
            Product(2, "Kahveci"),
            Product(3, "Gazozcu")
        )) {

        }
    }
}