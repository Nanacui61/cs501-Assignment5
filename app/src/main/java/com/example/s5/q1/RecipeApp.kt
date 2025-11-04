package com.example.s5.q1



import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeApp(vm: RecipeVM = viewModel()) {
    val nav = rememberNavController()
    val tabs = listOf(Routes.Home, Routes.Add, Routes.Settings)
    val back by nav.currentBackStackEntryAsState()
    val cur = back?.destination?.route

    Scaffold(
        topBar = { TopAppBar(title = { Text("Recipes") }) },
        bottomBar = {
            NavigationBar {
                tabs.forEach { r ->
                    val selected =
                        (r==Routes.Home && (cur?.startsWith(Routes.Detail.route)==true)) || cur==r.route
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            nav.navigate(r.route) {
                                // ► prevent duplicates & keep a clean root
                                launchSingleTop = true
                                popUpTo(nav.graph.startDestinationId){ saveState = true }
                                restoreState = true
                            }
                        },
                        icon = {}, label = { Text(r.label) }
                    )
                }
            }
        }
    ){ pad ->
        NavHost(nav, startDestination = Routes.Home.route, modifier = Modifier.padding(pad)) {
            // Home (list)
            composable(Routes.Home.route){
                val ui = vm.ui.collectAsState().value
                LazyColumn(Modifier.fillMaxSize().padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)){
                    items(ui.list){ r ->
                        Card(Modifier.fillMaxWidth().clickable { nav.navigate(Routes.Detail.of(r.id)) }) {
                            ListItem(headlineContent={ Text(r.title) }, supportingContent={ Text(r.ing, maxLines=1) })
                        }
                    }
                }
            }
            // Add (form)
            composable(Routes.Add.route){
                var t by remember{ mutableStateOf("") }
                var i by remember{ mutableStateOf("") }
                var s by remember{ mutableStateOf("") }
                Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)){
                    OutlinedTextField(t,{t=it},label={Text("Title")}, modifier=Modifier.fillMaxWidth())
                    OutlinedTextField(i,{i=it},label={Text("Ingredients")}, modifier=Modifier.fillMaxWidth(), minLines=3)
                    OutlinedTextField(s,{s=it},label={Text("Steps")}, modifier=Modifier.fillMaxWidth(), minLines=4)
                    Button(enabled = t.isNotBlank() && i.isNotBlank() && s.isNotBlank(),
                        onClick = {
                            val id = vm.add(t,i,s)
                            nav.navigate(Routes.Detail.of(id)){
                                // ► after add, go to Detail and keep Home as root
                                popUpTo(Routes.Home.route){ inclusive = false }
                                launchSingleTop = true
                            }
                        }) { Text("Save") }
                }
            }
            // Settings (placeholder)
            composable(Routes.Settings.route){ Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center){ Text("Settings") } }
            // Detail (read argument)
            composable(Routes.Detail.pattern){ entry ->
                val id = entry.arguments?.getString(Routes.Detail.ARG)?.toLongOrNull()
                val r = id?.let(vm::get)
                if (r==null) Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center){ Text("Not found") }
                else Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement=Arrangement.spacedBy(12.dp)){
                    Text(r.title, style = MaterialTheme.typography.headlineSmall)
                    Text("Ingredients:", style = MaterialTheme.typography.titleMedium); Text(r.ing)
                    Divider()
                    Text("Steps:", style = MaterialTheme.typography.titleMedium); Text(r.steps)
                    OutlinedButton(onClick = { nav.popBackStack() }){ Text("Back") }
                }
            }
        }
    }
}
