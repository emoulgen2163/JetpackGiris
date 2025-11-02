package com.mycompany.jetpackgiris.presentation

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingBasket
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringArrayResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mycompany.jetpackgiris.R
import com.mycompany.jetpackgiris.presentation.favourites.FavouriteScreen
import com.mycompany.jetpackgiris.presentation.main.MainScreen
import com.mycompany.jetpackgiris.presentation.ui.theme.JetpackGirisTheme
import com.mycompany.jetpackgiris.util.Routes
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JetpackGirisTheme {
                AppNavigation()
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {

    val bottomNavItems = stringArrayResource(R.array.app_nav)
    var selectedItem by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    bottomNavItems.forEachIndexed { index, item ->
                        when(index){
                            0 -> Text(item)
                            1 -> Text(item)
                            2 -> Text(item)
                        }
                    }
                }
            )
        },

        bottomBar = {
            NavigationBar {
                bottomNavItems.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = index == selectedItem,
                        icon = {
                            Icon(
                                imageVector = when(index){
                                    0 -> Icons.Filled.Home
                                    1 -> Icons.Filled.Favorite
                                    2 -> Icons.Filled.ShoppingBasket
                                    else -> Icons.Filled.Close
                                },
                                 contentDescription = null
                            )
                        },
                        onClick = {selectedItem = index},
                        label = {
                            bottomNavItems.forEachIndexed { index, item ->
                                when(index){
                                    0 -> Text("Home")
                                    1 -> Text("Favourites")
                                    2 -> Text("Cart")
                                    else -> Text("")
                                }
                            }
                        },
                        alwaysShowLabel = false
                    )
                }
            }
        }
    ) { paddingValues ->
        bottomNavItems.forEachIndexed { index, item ->
            when(index){
                0 -> MainScreen(innerPaddingValues = paddingValues)
                1 -> FavouriteScreen(innerPaddingValues = paddingValues)
            }
        }
    }
}