package com.example.s5.q3



import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.*
import androidx.navigation.compose.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BostonApp(){
    val nav = rememberNavController()
    Scaffold(topBar = {
        TopAppBar(
            title = { Text("Explore Boston") },
            navigationIcon = {
                val canGoBack = nav.previousBackStackEntry != null
                if (canGoBack) TextButton(onClick = { nav.popBackStack() }) { Text("Back") }
            }
        )
    }){ pad ->
        NavHost(nav, startDestination = BRoute.Home.route, modifier = Modifier.padding(pad)) {

            composable(BRoute.Home.route){
                Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)){
                    Text("Welcome to Boston!", style = MaterialTheme.typography.headlineSmall)
                    Button(onClick = { nav.navigate(BRoute.Categories.route) }) { Text("Start Tour") }
                }
            }

            composable(BRoute.Categories.route){
                val cats = listOf("Museums","Parks","Restaurants")
                LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)){
                    items(cats){ c ->
                        Button(onClick = { nav.navigate(BRoute.List.of(c)) }) { Text(c) }
                    }
                }
            }

            // list/{category}  (String argument)
            composable(
                route = BRoute.List.pattern,
                arguments = listOf(navArgument(BRoute.List.CAT){ type = NavType.StringType })
            ){ e ->
                val cat = e.arguments?.getString(BRoute.List.CAT) ?: ""
                val items = when(cat){
                    "Museums" -> listOf(1 to "MIT Museum", 2 to "MFA")
                    "Parks"   -> listOf(3 to "Boston Common", 4 to "Public Garden")
                    else      -> listOf(5 to "Regina Pizzeria", 6 to "Legal Sea Foods")
                }
                Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)){
                    Text("All $cat")
                    items.forEach { (id,name) ->
                        Button(onClick = { nav.navigate(BRoute.Detail.of(cat, id)) }) { Text(name) }
                    }
                    Spacer(Modifier.height(12.dp))
                    // Go Home & clear stack (inclusive = true)
                    OutlinedButton(onClick = {
                        nav.navigate(BRoute.Home.route){
                            popUpTo(BRoute.Home.route){ inclusive = true }
                            launchSingleTop = true
                        }
                    }){ Text("Back to Home (clear stack)") }
                }
            }

            // detail/{category}/{id}  (String + Int args)
            composable(
                route = BRoute.Detail.pattern,
                arguments = listOf(
                    navArgument(BRoute.Detail.CAT){ type = NavType.StringType },
                    navArgument(BRoute.Detail.ID ){ type = NavType.IntType }
                )
            ){ e ->
                val cat = e.arguments?.getString(BRoute.Detail.CAT) ?: ""
                val id  = e.arguments?.getInt(BRoute.Detail.ID) ?: -1
                Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)){
                    Text("Category: $cat")
                    Text("Place ID: $id")
                    Text("Details about the selected location...")
                    Button(onClick = { nav.popBackStack() }) { Text("Up") }
                    OutlinedButton(onClick = {
                        // simulate a “full cycle” → go Home and disable back
                        nav.navigate(BRoute.Home.route){
                            popUpTo(BRoute.Home.route){ inclusive = true } // clears everything
                            launchSingleTop = true
                        }
                    }) { Text("Finish Tour (Home)") }
                }
            }
        }
    }
}
