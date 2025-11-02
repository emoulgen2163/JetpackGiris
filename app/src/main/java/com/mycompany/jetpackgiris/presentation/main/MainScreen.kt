package com.mycompany.jetpackgiris.presentation.main

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.mycompany.jetpackgiris.data.model.Product
import com.mycompany.jetpackgiris.presentation.components.MainItem


@Composable
fun MainScreen(modifier: Modifier = Modifier, innerPaddingValues: PaddingValues = PaddingValues(), mainViewModel: MainViewModel = hiltViewModel()){
    MainContent(modifier, innerPaddingValues) {
        mainViewModel.addProduct(it)
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainContent(modifier: Modifier = Modifier, innerPaddingValues: PaddingValues = PaddingValues(), addProduct: (Product) -> Unit) {
    val productList = listOf(
        Product(1, "Simitçi"),
        Product(2, "Kahveci"),
        Product(3, "Gazozcu")
    ) // Example product list

    LazyColumn(Modifier
        .fillMaxSize()
        .background(Color.White)
        .padding(innerPaddingValues)) {
        items(productList){
            MainItem(modifier,it.title) {
                addProduct(it)
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MainScreen()
}