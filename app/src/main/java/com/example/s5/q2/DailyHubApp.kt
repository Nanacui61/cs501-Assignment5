package com.example.s5.q2


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DailyHubApp(
    notesVM: NotesVM = viewModel(),
    tasksVM: TasksVM = viewModel()
){
    val nav = rememberNavController()
    val tabs = listOf(Hub.Notes, Hub.Tasks, Hub.Calendar)
    val back by nav.currentBackStackEntryAsState()
    val cur = back?.destination?.route

    Scaffold(
        topBar = { TopAppBar(title = { Text("My Daily Hub") }) },
        bottomBar = {
            NavigationBar {
                tabs.forEach { r ->
                    NavigationBarItem(
                        selected = cur == r.route,
                        onClick = {
                            nav.navigate(r.route){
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
        NavHost(nav, startDestination = Hub.Notes.route, modifier = Modifier.padding(pad)) {
            // Notes
            composable(Hub.Notes.route){
                val t by notesVM.text.collectAsState()
                Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)){
                    Text("Notes", style = MaterialTheme.typography.titleLarge)
                    OutlinedTextField(value = t, onValueChange = { notesVM.text.value = it }, modifier = Modifier.fillMaxWidth(), minLines = 5)
                }
            }
            // Tasks
            composable(Hub.Tasks.route){
                val items by tasksVM.list.collectAsState()
                Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)){
                    Text("Tasks", style = MaterialTheme.typography.titleLarge)
                    items.forEachIndexed { i, task ->
                        Row { Checkbox(task.done, onCheckedChange={ tasksVM.toggle(i) }); Text(task.label) }
                    }
                }
            }
            // Calendar (placeholder)
            composable(Hub.Calendar.route){
                Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) { Text("Calendar Placeholder") }
            }
        }
    }
}
