package com.foodwise.app
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.foodwise.app.data.RoomFoodRepository
import com.foodwise.app.domain.AddFoodUseCase
import com.foodwise.app.domain.DeleteFoodUseCase
import com.foodwise.app.domain.FoodRecord
import com.foodwise.app.domain.FoodRepository
import kotlinx.coroutines.launch
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repository: FoodRepository = RoomFoodRepository(applicationContext)
        val addFood = AddFoodUseCase(repository)
        val deleteFood = DeleteFoodUseCase(repository)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = androidx.compose.ui.graphics.Color(0xFF176B4D),
                    background = androidx.compose.ui.graphics.Color(0xFFF7F5EC)
                )
            ) {
                val scope = rememberCoroutineScope()
                var foods by remember { mutableStateOf(emptyList<FoodRecord>()) }
                var name by remember { mutableStateOf("") }
                var error by remember { mutableStateOf("") }
                LaunchedEffect(Unit) { foods = repository.listFoods() }
                Scaffold { p ->
                    LazyColumn(
                        Modifier.fillMaxSize().padding(p).padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            Text("FOODWISE", color = MaterialTheme.colorScheme.primary)
                            Text(
                                "Eat well. Live wisely.",
                                style = MaterialTheme.typography.headlineMedium
                            )
                            Text("Your personal food and nutrition workspace.")
                        }
                        item {
                            OutlinedTextField(name, {
                                name = it
                            }, label = { Text("Food name") }, modifier = Modifier.fillMaxWidth())
                            Button(onClick = {
                                scope.launch {
                                    runCatching { addFood(name) }.onSuccess {
                                        foods =
                                            repository.listFoods()
                                        name = ""
                                        error = ""
                                    }.onFailure { error = it.message ?: "Could not save food" }
                                }
                            }, modifier = Modifier.padding(top = 8.dp)) { Text("Add food") }
                            if (error.isNotEmpty()){
                                Text(
                                    error,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                        item { Text("My foods", style = MaterialTheme.typography.titleLarge) }
                        if (foods.isEmpty())item { Text("No foods saved yet.") }
                        items(foods.size) { i ->
                            ElevatedCard(Modifier.fillMaxWidth()) {
                                Row(
                                    Modifier.fillMaxWidth().padding(16.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(Modifier.weight(1f)) {
                                        Text(
                                            foods[i].name,
                                            style = MaterialTheme.typography.titleMedium
                                        )
                                        Text("State: ${foods[i].state.name.lowercase()}")
                                    }
                                    TextButton(onClick = {
                                        scope.launch {
                                            runCatching { deleteFood(foods[i].id) }.onSuccess {
                                                foods =
                                                    repository.listFoods()
                                            }.onFailure {
                                                error =
                                                    it.message ?: "Could not remove food"
                                            }
                                        }
                                    }) { Text("Remove") }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
