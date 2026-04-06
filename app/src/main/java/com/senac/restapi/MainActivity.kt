package com.senac.restapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.senac.restapi.Cards.ProductCard
import com.senac.restapi.Screens.DetalhesScreen
import com.senac.restapi.Screens.MainScreen


import com.senac.restapi.Screens.RouteDetalhes
import com.senac.restapi.Screens.RouteMain
import com.senac.restapi.ViewModel.ProductViewModel
import com.senac.restapi.ui.theme.RestAPITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RestAPITheme {
                MyRestApiApplication()

                }
            }
        }
    }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyRestApiApplication() {
    val backStack = rememberNavBackStack(RouteMain)

    NavDisplay(
        backStack = backStack,
        entryProvider = { key ->
            when (key) {

                is RouteMain -> NavEntry(key) {
                    MainScreen(
                        onNavigate = { productId ->
                            backStack.add(RouteDetalhes(productId))
                        }
                    )
                }

                is RouteDetalhes -> NavEntry(key) {
                    DetalhesScreen(
                        productId = key.id,
                        onBack = {
                            backStack.removeLastOrNull()
                        }
                    )
                }

                else -> {
                    error("Unknown route: $key")
                }
            }
        }
    )
}
